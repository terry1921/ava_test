package dev.terry1921.avatest.ui

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.terry1921.avatest.domain.model.CostumerField
import dev.terry1921.avatest.domain.model.FieldType

@Composable
fun FieldItem(
    field: CostumerField,
    value: String,
    error: String?,
    onChange: (String) -> Unit
) {
    when (field.type) {
        FieldType.Text -> LabeledTextField(
            label = field.title,
            value = value,
            error = error,
            onChange = { onChange(it) },
        )

        is FieldType.Checkbox -> TODO()
        is FieldType.Select -> {
            val options = field.values?.map { it to it } ?: emptyList()
            LabeledDropdown(
                label = field.title,
                options = options.map { it.first to it.second },
                value = value,
                error = error,
                onChange = { onChange(it) }
            )
        }

        is FieldType.Unknown -> TODO()
    }
}

@Preview
@Composable
fun FieldItemPreview() {
    Surface {
        FieldItem(
            field = mockData,
            value = "",
            error = null,
            onChange = {}
        )
    }
}

val mockData = CostumerField(
    title = "lastname",
    req = true,
    group = "",
    visible = true,
    order = 2,
    maxLength = 100,
    type = FieldType.Text,
    newline = false,
    hideTitle = false,
    split = false,
    mapper = "Itdata\\Laravel\\CountrySpecific\\LatviaMapper",
    clientZoneVisible = true,
    clientZoneEditable = false,
    clientZoneCheck = null,
    clientZoneRequired = false,
    clVisible = false,
    step = 0,
    autoApprove = false,
    conditionType = 0,
    condition = emptyList(),
    regex = "^[a-zA-ZĀČĒĢĪĶĻŅŠŪŽāčēģīķļšūžņ\\-\\ ]*$",
    values = null,
)
