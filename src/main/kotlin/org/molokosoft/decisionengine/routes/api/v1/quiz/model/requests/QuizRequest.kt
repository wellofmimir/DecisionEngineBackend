package org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.model.Validatable

@Serializable
data class Decision(
    val id: String,
    val title: String
)

@Serializable
data class Option(
    val id: String,
    val name: String
)

@Serializable
data class QuizRequest(
    val decision: Decision,
    val options: List<Option>
) : Validatable {
    override fun validate() {
        require(decision.id.isNotBlank()) {
            "Decision ID must not be blank."
        }

        require(decision.title.isNotBlank()) {
            "Decision title must not be blank."
        }

        require(options.size in 2..10) {
            "A quiz requires between 2 and 10 options."
        }

        require(options.all { it.id.isNotBlank() }) {
            "Option IDs must not be blank."
        }

        require(options.all { it.name.isNotBlank() }) {
            "Option names must not be blank."
        }

        require(options.map { it.id }.distinct().size == options.size) {
            "Option IDs must be unique."
        }
    }
}