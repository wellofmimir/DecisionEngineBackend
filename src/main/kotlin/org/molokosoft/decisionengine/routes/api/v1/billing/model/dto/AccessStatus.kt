package org.molokosoft.decisionengine.routes.api.v1.billing.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class AccessStatus(
    val remainingUsages: Int
)
