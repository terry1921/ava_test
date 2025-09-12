package dev.terry1921.avatest

import dev.terry1921.avatest.domain.model.CostumerField
import kotlinx.coroutines.test.runTest
import dev.terry1921.avatest.ui.FormViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

class ValidationTest {

    @Test
    fun emailValidation() = runTest {
        val vm = FormViewModel(getFieldsUseCase = FakeUseCase())
        val email = mockEmailField
        val error = vm.run {
            val method = this::class.java.getDeclaredMethod("validate", CostumerField::class.java, String::class.java)
            method.isAccessible = true
            method.invoke(this, email, "Invalid email address") as String?
        }
        assertEquals("Invalid email address", error)
    }

}