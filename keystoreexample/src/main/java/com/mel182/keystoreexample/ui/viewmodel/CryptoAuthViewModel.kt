package com.mel182.keystoreexample.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.mel182.keystoreexample.data.CryptoAuth
import com.mel182.keystoreexample.data.CryptoViewAction
import com.mel182.keystoreexample.data.ViewState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CryptoAuthViewModel: ViewModel() {

    private val _viewState = MutableStateFlow(ViewState())
    val viewState = _viewState.asStateFlow()

    fun performAction(action: CryptoViewAction) {

        when (action) {
            is CryptoViewAction.Encrypt -> handleEncryption(plainText = action.text)
        }
    }

    private fun handleEncryption(plainText: String) {
        val encryptedText = CryptoAuth.encrypt(plainText = plainText)
        val decryptedText = CryptoAuth.decrypt(encryptedBase64 = encryptedText)
        _viewState.update { it.copy(encryptedValue = encryptedText, decryptedValue = decryptedText) }
    }

}