@file:OptIn(ExperimentalMaterial3AdaptiveApi::class)

package com.mel182.keystoreexample.ui.tablet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mel182.keystoreexample.data.KeyStoreExample
import com.mel182.keystoreexample.ui.KeyStoreWithAuth
import com.mel182.keystoreexample.ui.KeyStoreWithoutAuth
import com.mel182.keystoreexample.ui.NoItemSelected
import kotlinx.coroutines.launch

@Composable
fun TabletView(
    items: List<KeyStoreExample>,
    modifier: Modifier = Modifier
) {

    val scope = rememberCoroutineScope()
    val navigator = rememberListDetailPaneScaffoldNavigator<String>()
    val selectedItem = rememberSaveable { mutableStateOf<String?>(null) }

    NavigableListDetailPaneScaffold(
        modifier = modifier,
        navigator = navigator,
        listPane = {
            AnimatedPane {
                Row {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight()
                            .weight(1f)
                    ) {
                        items.forEach { item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        scope.launch {
                                            navigator.navigateTo(
                                                pane = ListDetailPaneScaffoldRole.Detail,
                                                contentKey = item.key
                                            )
                                        }
                                    }
                            ) {
                                Text(
                                    text = stringResource(id = item.title),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(all = 16.dp),
                                    color = if (item.key == selectedItem.value) MaterialTheme.colorScheme.primary else Color.Unspecified
                                )
                            }
                        }
                    }

                    VerticalDivider(modifier = Modifier.fillMaxHeight())
                }
            }
        },
        detailPane = {
            AnimatedPane {

                val selectedExample =
                    navigator.currentDestination?.contentKey

                selectedItem.value = selectedExample


                when (selectedExample) {

                    KeyStoreExample.KeystoreWithoutAuth.key -> Scaffold(topBar = {
                        Text(
                            text = stringResource(id = KeyStoreExample.KeystoreWithoutAuth.title),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }) { paddingValues ->
                        KeyStoreWithoutAuth(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                        )
                    }

                    KeyStoreExample.KeystoreWithAuth.key -> Scaffold(topBar = {
                        Text(
                            text = stringResource(id = KeyStoreExample.KeystoreWithAuth.title),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }) { paddingValues ->
                        KeyStoreWithAuth(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                        )
                    }

                    else -> {
                        NoItemSelected(modifier = Modifier
                            .fillMaxSize()
                        )
                    }
                }
            }
        }
    )
}