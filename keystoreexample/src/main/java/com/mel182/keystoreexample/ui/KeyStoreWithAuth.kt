package com.mel182.keystoreexample.ui

import android.content.Context
import android.widget.Toast
import androidx.biometric.AuthenticationRequest
import androidx.biometric.AuthenticationRequest.Companion.biometricRequest
import androidx.biometric.AuthenticationResult
import androidx.biometric.BiometricManager
import androidx.biometric.compose.rememberAuthenticationLauncher
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mel182.keystoreexample.R
import com.mel182.keystoreexample.data.CryptoViewAction
import com.mel182.keystoreexample.ui.container.KeyStoreExampleContainer
import com.mel182.keystoreexample.ui.viewmodel.CryptoAuthViewModel

@Composable
fun KeyStoreWithAuth(modifier: Modifier = Modifier) {

    val viewModel = viewModel<CryptoAuthViewModel>()
    val viewState = viewModel.viewState.collectAsStateWithLifecycle()
    val text = remember { mutableStateOf("") }
    val context = LocalContext.current
    val toastText = stringResource(id = R.string.biometric_not_available)
    val biometricTitle = stringResource(R.string.authenticate)
    val fallbackText = stringResource(R.string.cancel)
    val biometricSubTitle = stringResource(R.string.biometric_request_sub_title)

    val authLauncher = rememberAuthenticationLauncher { result ->
        when (result) {
            is AuthenticationResult.Success ->
                viewModel.performAction(action = CryptoViewAction.Encrypt(text.value))

            is AuthenticationResult.Error -> context.showToast(result.errString)
            is AuthenticationResult.CustomFallbackSelected -> Unit // User pressed "Cancel"
        }
    }

    KeyStoreExampleContainer(
        textFieldText = text.value,
        viewState = viewState,
        modifier = modifier,
        onTextFieldValueChange = { value ->
            text.value = value
        },
        onEncryptButtonClicked = {
            if (context.canUseStrongBiometrics()) {
                authLauncher.launch(
                    encryptAuthRequest(
                        title = biometricTitle,
                        fallbackText = fallbackText,
                        subTitle = biometricSubTitle
                    )
                )
            } else {
                context.showToast(message = toastText)
            }
        }
    )
}

private fun encryptAuthRequest(
    title: String,
    fallbackText: String,
    subTitle: String
): AuthenticationRequest = biometricRequest(
    title = title,
    AuthenticationRequest.Biometric.Fallback.CustomOption(text = fallbackText)
) {
    setSubtitle(subTitle)
    setMinStrength(AuthenticationRequest.Biometric.Strength.Class3()) // The key in CryptoAuth only accepts strong (Class 3) biometrics
}

private fun Context.canUseStrongBiometrics(): Boolean =
    BiometricManager.from(this)
        .canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) == BiometricManager.BIOMETRIC_SUCCESS

private fun Context.showToast(message: CharSequence) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
