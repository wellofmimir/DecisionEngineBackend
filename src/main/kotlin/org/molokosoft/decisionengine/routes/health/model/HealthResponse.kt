package org.molokosoft.decisionengine.routes.health.model

import kotlinx.serialization.Serializable

@Serializable
data class HealthResponse(
    val status: String
)
