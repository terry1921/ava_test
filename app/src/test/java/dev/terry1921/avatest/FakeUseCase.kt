package dev.terry1921.avatest

import dev.terry1921.avatest.data.remote.repository.ICostumerFieldRepository
import dev.terry1921.avatest.domain.usecase.GetCostumerFieldsUseCase
import kotlinx.coroutines.flow.flow

class FakeUseCase : GetCostumerFieldsUseCase(
    repository = object : ICostumerFieldRepository {
        override fun getForm() = flow {
            emit(
                listOf(
                    mockEmailField,
                    mockGenderField,
                    mockPhoneField,
                    mockLastName,
                )
            )
        }
    }
)