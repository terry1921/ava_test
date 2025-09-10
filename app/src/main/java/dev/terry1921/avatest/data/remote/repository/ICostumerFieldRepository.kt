package dev.terry1921.avatest.data.remote.repository

import dev.terry1921.avatest.domain.model.CostumerField
import kotlinx.coroutines.flow.Flow

fun interface ICostumerFieldRepository {
    fun getForm(): Flow<List<CostumerField>>
}