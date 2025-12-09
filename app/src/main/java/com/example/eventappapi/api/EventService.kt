package com.example.eventappapi.api

import com.example.eventappapi.model.ApiResponse
import com.example.eventappapi.model.Event
import retrofit2.http.GET

interface EventService {
    @GET("event-api-php.php") // nama file PHP-mu
    suspend fun getEvents(): ApiResponse<List<Event>>
}
