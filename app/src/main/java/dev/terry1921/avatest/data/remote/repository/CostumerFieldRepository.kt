package dev.terry1921.avatest.data.remote.repository

import dev.terry1921.avatest.data.dto.CostumerFieldDto
import dev.terry1921.avatest.data.remote.service.ApiService
import dev.terry1921.avatest.domain.model.CostumerField
import dev.terry1921.avatest.domain.model.FieldType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import timber.log.Timber
import javax.inject.Inject

class CostumerFieldRepository @Inject constructor(
    private val api: ApiService,
) : ICostumerFieldRepository {

    @Volatile
    private var cache: List<CostumerField>? = null

    override fun getForm(): Flow<List<CostumerField>> = flow {
        val cached = cache
        if (cached != null) {
            emit(cached)
            return@flow
        }
        val response = api.getFormData()
        Timber.tag("Retrofit").d("response -> $response")
        val remote = api.getFormData().data.mapNotNull { it.toDomainOrNull() }
            .filter { it.visible }
            .sortedBy { it.order }
        cache = remote
        emit(remote)
    }.flowOn(Dispatchers.IO)

    private fun Map.Entry<String, CostumerFieldDto>.toDomainOrNull(): CostumerField? {
        val fieldType = when (value.type.lowercase()) {
            "text" -> FieldType.Text
            "select" -> FieldType.Select(
                value.values?.asList()?.map { it.toString() } ?: emptyList()
            )

            "checkbox" -> FieldType.Checkbox(
                value.clientZoneCheck == "1" || value.clientZoneCheck?.lowercase() == "true"
            )

            else -> FieldType.Unknown(value.type)
        }
        return try {
            // customer-birthday title -> Birthday
            val title = key.split("-").getOrNull(1)?.replaceFirstChar { it.uppercase() } ?: key
            CostumerField(
                title = title,
                req = value.req,
                group = value.group,
                visible = value.visible,
                order = value.order,
                maxLength = value.maxLength,
                type = fieldType,
                newline = value.newline,
                hideTitle = value.hideTitle,
                split = value.split,
                mapper = value.mapper,
                clientZoneVisible = value.clientZoneVisible,
                clientZoneEditable = value.clientZoneEditable,
                clientZoneCheck = value.clientZoneCheck,
                clientZoneRequired = value.clientZoneRequired,
                clVisible = value.clVisible,
                step = value.step,
                autoApprove = value.autoApprove,
                conditionType = value.conditionType,
                condition = value.condition,
                regex = value.regex
            )
        } catch (e: Exception) {
            null
        }
    }
}