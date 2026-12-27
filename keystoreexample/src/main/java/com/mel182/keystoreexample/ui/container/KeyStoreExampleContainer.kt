package com.mel182.keystoreexample.ui.container

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mel182.keystoreexample.R
import com.mel182.keystoreexample.data.ViewState

@Composable
fun KeyStoreExampleContainer(
    textFieldText: String,
    viewState: State<ViewState>,
    modifier: Modifier = Modifier,
    onTextFieldValueChange: (String) -> Unit,
    onEncryptButtonClicked: () -> Unit
) {

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            TextField(
                value = textFieldText, modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onValueChange = {
                    onTextFieldValueChange(it)
                }
            )

            Button(
                modifier = Modifier.padding(end = 16.dp),
                onClick = {
                    onEncryptButtonClicked()
                }
            ) {
                Text(stringResource(id = R.string.encrypt))
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = stringResource(id = R.string.encrypted_text))
            Text(viewState.value.encryptedValue, fontWeight = FontWeight.Bold)
            Text(text = stringResource(id = R.string.decrypted_text))
            Text(viewState.value.decryptedValue, fontWeight = FontWeight.Bold)
        }
    }
}