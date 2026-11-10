package org.molokosoft.decisionengine.routes.api.v1.security.model.requests

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.model.Validatable

@Serializable
data class PromptReconnaissanceRequest(
    val prompt: String
) : Validatable {
    override fun validate() {
    }
}