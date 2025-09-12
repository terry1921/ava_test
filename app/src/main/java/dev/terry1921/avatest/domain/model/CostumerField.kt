package dev.terry1921.avatest.domain.model

sealed class FieldType {
    object Text : FieldType()
    data class Select(val options: List<String>) : FieldType()
    data class Checkbox(val check: Boolean) : FieldType()
    data class Unknown(val type: String) : FieldType()
}

data class CostumerField(
    val title: String = "",
    val req: Boolean,
    val group: String,
    val visible: Boolean,
    val order: Int,
    val maxLength: Int?,
    val type: FieldType,
    val newline: Boolean,
    val hideTitle: Boolean,
    val split: Boolean,
    val mapper: String,
    val clientZoneVisible: Boolean,
    val clientZoneEditable: Boolean,
    val clientZoneCheck: String?,
    val clientZoneRequired: Boolean,
    val clVisible: Boolean,
    val step: Int,
    val autoApprove: Boolean,
    val conditionType: Int,
    val condition: List<Any>,
    val regex: String?,
    val values: List<String>? = null
)
