package dev.terry1921.avatest.data.remote.service

import dev.terry1921.avatest.data.dto.CostumerForm
import retrofit2.http.GET

fun interface ApiService {

    @GET("/api/costumer/form")
    suspend fun getFormData(): CostumerForm

}