package dev.terry1921.avatest

import dev.terry1921.avatest.domain.model.CostumerField
import dev.terry1921.avatest.domain.model.FieldType

val mockEmailField = CostumerField(
    title = "Email",
    req = true,
    group = "",
    visible = true,
    order = 4,
    maxLength = 50,
    type = FieldType.Text,
    newline = false,
    hideTitle = false,
    split = false,
    mapper = "Itdata\\Laravel\\CountrySpecific\\LatviaMapper",
    clientZoneVisible = true,
    clientZoneEditable = true,
    clientZoneCheck = "email",
    clientZoneRequired = false,
    clVisible = false,
    step = 0,
    autoApprove = true,
    conditionType = 0,
    condition = emptyList(),
    regex = "^(?:[A-z0-9_%+-]+\\.)*[A-z0-9_%+-]+@[A-z0-9][A-z0-9-]*(?:\\.[A-z]+)+$",
    values = null
)

val mockPhoneField = CostumerField(
    title = "Phone",
    req = true,
    group = "",
    visible = true,
    order = 3,
    maxLength = 50,
    type = FieldType.Text,
    newline = false,
    hideTitle = false,
    split = false,
    mapper = "Itdata\\Laravel\\CountrySpecific\\LatviaMapper",
    clientZoneVisible = true,
    clientZoneEditable = true,
    clientZoneCheck = "sms",
    clientZoneRequired = false,
    clVisible = false,
    step = 0,
    autoApprove = true,
    conditionType = 0,
    condition = emptyList(),
    regex = "^2[0-9]{7}$",
    values = null
)

val mockGenderField = CostumerField(
    title = "Gender",
    req = true,
    group = "",
    visible = false,
    order = 1000,
    maxLength = null,
    type = FieldType.Select(options = listOf("Male", "Female", "Unknown")),
    newline = false,
    hideTitle = false,
    split = false,
    mapper = "Itdata\\Laravel\\CountrySpecific\\LatviaMapper",
    clientZoneVisible = false,
    clientZoneEditable = false,
    clientZoneCheck = null,
    clientZoneRequired = false,
    clVisible = false,
    step = 0,
    autoApprove = false,
    conditionType = 0,
    condition = emptyList(),
    regex = null,
    values = listOf("Male", "Female", "Unknown")
)

val mockLastName = CostumerField(
    title = "LastName",
    req = true,
    group = "",
    visible = true,
    order = 2,
    maxLength = 150,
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
    values = null
)
