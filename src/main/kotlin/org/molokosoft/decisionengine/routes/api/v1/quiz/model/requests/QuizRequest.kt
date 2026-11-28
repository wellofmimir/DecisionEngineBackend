package org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.model.Validatable

@Serializable
data class Decision(
    val id: String,
    val title: String
)

@Serializable
data class QuizRequest(
    val decision: Decision
) : Validatable {
    override fun validate() {
        require(decision.id.isNotBlank()) {
            "Decision ID must not be blank."
        }

        require(decision.title.isNotBlank()) {
            "Decision title must not be blank."
        }
    }
}