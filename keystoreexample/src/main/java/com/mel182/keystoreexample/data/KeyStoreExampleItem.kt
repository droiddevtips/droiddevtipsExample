package com.mel182.keystoreexample.data

import com.mel182.keystoreexample.R

sealed class KeyStoreExample(val order: Int, val key: String, val title: Int) {
    data object KeystoreWithoutAuth :
        KeyStoreExample(
            order = 1,
            key = "key_store",
            title = R.string.keystore_without_auth_title
        )

    data object KeystoreWithAuth :
        KeyStoreExample(
            order = 2,
            key = "key_store_auth",
            title = R.string.keystore_with_auth_title
        )
}
