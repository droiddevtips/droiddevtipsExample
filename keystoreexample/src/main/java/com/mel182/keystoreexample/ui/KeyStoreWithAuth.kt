package com.mel182.keystoreexample.ui

import android.content.Context
import android.widget.Toast
import androidx.biometric.AuthenticationRequest
import androidx.biometric.AuthenticationRequest.Companion.biometricRequest
import androidx.biometric.AuthenticationResult
import androidx.biometric.BiometricManager
import androidx.biometric.compose.rememberAuthenticationLauncher
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mel182.keystoreexample.data.CryptoViewAction

@Composable
fun KeyStoreWithAuth(modifier: Modifier = Modifier) {

    val viewModel = viewModel<CryptoAuthViewModel>()
    val viewState = viewModel.viewState.collectAsStateWithLifecycle()
    val text = remember { mutableStateOf("") }
    val context = LocalContext.current

    val authLauncher = rememberAuthenticationLauncher { result ->
        when (result) {
            is AuthenticationResult.Success ->
                viewModel.performAction(action = CryptoViewAction.Encrypt(text.value))
            is AuthenticationResult.Error -> context.showToast(result.errString)
            is AuthenticationResult.CustomFallbackSelected -> Unit // User pressed "Cancel"
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxWidth().wrapContentHeight().padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            TextField(
                value = text.value, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                onValueChange = {
                    text.value = it
                }
            )

            Button(modifier = Modifier.padding(end = 16.dp),onClick = {
                if (context.canUseStrongBiometrics()) {
                    authLauncher.launch(encryptAuthRequest())
                } else {
                    context.showToast("Biometric authentication is not available or not enrolled")
                }
            }) {
                Text("Encrypt")
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Encrypted text")
            Text(viewState.value.encryptedValue, fontWeight = FontWeight.Bold)
            Text("Decrypted text")
            Text(viewState.value.decryptedValue, fontWeight = FontWeight.Bold)
        }
    }


}

private fun encryptAuthRequest(): AuthenticationRequest = biometricRequest(
    title = "Authenticate",
    AuthenticationRequest.Biometric.Fallback.CustomOption(text = "Cancel")
) {
    setSubtitle("Confirm your identity to encrypt data")
    setMinStrength(AuthenticationRequest.Biometric.Strength.Class3()) // The key in CryptoAuth only accepts strong (Class 3) biometrics
}

private fun Context.canUseStrongBiometrics(): Boolean =
    BiometricManager.from(this)
        .canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) == BiometricManager.BIOMETRIC_SUCCESS

private fun Context.showToast(message: CharSequence) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
