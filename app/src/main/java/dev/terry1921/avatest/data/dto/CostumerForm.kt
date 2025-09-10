package dev.terry1921.avatest.data.dto

import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName

data class CostumerForm(
    @SerializedName("ok") val ok: Int,
    @SerializedName("data") val data: Map<String, CostumerFieldDto>
)

data class CostumerFieldDto(
    @SerializedName("req") val req: Boolean,
    @SerializedName("group") val group: String,
    @SerializedName("visible") val visible: Boolean,
    @SerializedName("order") val order: Int,
    @SerializedName("maxlength") val maxLength: Int,
    @SerializedName("type") val type: String,
    @SerializedName("newline") val newline: Boolean,
    @SerializedName("hidetitle") val hideTitle: Boolean,
    @SerializedName("split") val split: Boolean,
    @SerializedName("mapper") val mapper: String,
    @SerializedName("clientzone_visible") val clientZoneVisible: Boolean,
    @SerializedName("clientzone_editable") val clientZoneEditable: Boolean,
    @SerializedName("clientzone_check") val clientZoneCheck: String?,
    @SerializedName("clientzone_required") val clientZoneRequired: Boolean,
    @SerializedName("clVisible") val clVisible: Boolean,
    @SerializedName("step") val step: Int,
    @SerializedName("autoApprove") val autoApprove: Boolean,
    @SerializedName("conditionType") val conditionType: Int,
    @SerializedName("condition") val condition: List<Any>,
    @SerializedName("regex") val regex: String?,
    @JsonAdapter(ValuesAdapter::class)
    @SerializedName("values") val values: Values? = null
)

sealed class Values {
    data class ListValues(val list: List<String>) : Values()
    data class MapValues(val map: Map<String, String>) : Values()

    /** Convenience helpers */
    fun asList(): List<String> = when (this) {
        is ListValues -> list
        is MapValues  -> map.values.toList() // or map.keys.toList() depending on your UX
    }
}
