package com.mel182.keystoreexample.data

sealed interface CryptoViewAction {
    data class Encrypt(val text:String): CryptoViewAction
}