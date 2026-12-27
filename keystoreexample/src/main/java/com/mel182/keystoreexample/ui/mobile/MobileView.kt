package com.mel182.keystoreexample.ui.mobile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.mel182.keystoreexample.data.KeyStoreExample
import com.mel182.keystoreexample.ui.KeyStoreWithAuth
import com.mel182.keystoreexample.ui.KeyStoreWithoutAuth

@Composable
fun MobileView(
    items: List<KeyStoreExample>,
    modifier: Modifier = Modifier
) {

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier
    ) {
        PrimaryTabRow(selectedTabIndex = selectedTabIndex) {
            items.forEachIndexed { index, item ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = { Text(text = stringResource(id = item.title)) }
                )
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (selectedTabIndex) {
                0 -> KeyStoreWithoutAuth(modifier = Modifier.fillMaxSize())
                1 -> KeyStoreWithAuth(modifier = Modifier.fillMaxSize())
            }
        }
    }
}