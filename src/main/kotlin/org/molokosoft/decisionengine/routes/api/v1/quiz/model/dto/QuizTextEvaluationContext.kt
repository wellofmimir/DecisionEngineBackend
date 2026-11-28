package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import org.molokosoft.decisionengine.routes.model.Validatable


@Serializable
data class QuizTextEvaluationContext(
    val category: String,
    val metadata: Map<String, JsonElement>
) : Validatable {

    override fun validate() {
        require(category.isNotBlank()) {
            "Context category must not be blank."
        }

        require(metadata.keys.none { it.isBlank() }) {
            "Context metadata keys must not be blank."
        }
    }
}