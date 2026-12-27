package com.mel182.keystoreexample.app

import android.app.Application
import com.mel182.keystoreexample.data.Crypto
import com.mel182.keystoreexample.data.CryptoAuth

class KeyStoreApp: Application() {

    override fun onCreate() {
        super.onCreate()
        Crypto.init(applicationContext)
        CryptoAuth.init(applicationContext)
    }
}