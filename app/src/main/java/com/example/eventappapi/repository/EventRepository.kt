package com.example.eventappapi.repository

import com.example.eventappapi.api.RetrofitInstance
import com.example.eventappapi.model.Event

class EventRepository {
    suspend fun getEvents(): List<Event> {
        val response = RetrofitInstance.api.getEvents()
        return response.data // ambil list Event dari field 'data'
    }
}
