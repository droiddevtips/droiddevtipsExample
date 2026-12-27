package com.mel182.keystoreexample.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mel182.keystoreexample.data.CryptoViewAction
import com.mel182.keystoreexample.ui.container.KeyStoreExampleContainer
import com.mel182.keystoreexample.ui.viewmodel.CryptoViewModel

@Composable
fun KeyStoreWithoutAuth(modifier: Modifier = Modifier) {

    val viewModel = viewModel<CryptoViewModel>()
    val viewState = viewModel.viewState.collectAsStateWithLifecycle()
    val text = remember { mutableStateOf("") }

    KeyStoreExampleContainer(
        textFieldText = text.value,
        viewState = viewState,
        modifier = modifier,
        onTextFieldValueChange = { value ->
            text.value = value
        },
        onEncryptButtonClicked = {
            viewModel.performAction(action = CryptoViewAction.Encrypt(text.value))
        }
    )
}