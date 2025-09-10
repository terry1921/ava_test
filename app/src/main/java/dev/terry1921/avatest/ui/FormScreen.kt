package dev.terry1921.avatest.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.terry1921.avatest.R

@Composable
fun FormScreen(vm: FormViewModel) {
    val fields by vm.fields.collectAsState()
    val state by vm.state.collectAsState()
    val context = LocalContext.current

    Row(
        Modifier.fillMaxWidth()
            .height(56.dp)
            .background(MaterialTheme.colorScheme.primary),
    ){}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(Modifier.height(56.dp))
        fields.forEach { field ->
            FieldItem(
                field = field,
                value = state[field.title]?.value.orEmpty(),
                error = state[field.title]?.error,
                onChange = { vm.onValueChange(field, it) }
            )
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            val ok = vm.onSubmit()
            Toast.makeText(
                context,
                if (ok) context.getString(R.string.form_valid) else context.getString(R.string.form_invalid),
                Toast.LENGTH_SHORT
            ).show()
        }, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(id = R.string.submit))
        }
    }
}