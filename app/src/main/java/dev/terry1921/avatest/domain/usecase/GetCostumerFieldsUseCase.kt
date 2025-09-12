package dev.terry1921.avatest.domain.usecase

import dev.terry1921.avatest.data.remote.repository.ICostumerFieldRepository
import dev.terry1921.avatest.domain.model.CostumerField
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

open class GetCostumerFieldsUseCase @Inject constructor(
    private val repository: ICostumerFieldRepository
) {
    operator fun invoke(): Flow<List<CostumerField>> = repository.getForm()
}