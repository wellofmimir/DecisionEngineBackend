package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import org.molokosoft.decisionengine.routes.model.Validatable

@Serializable
data class QuizTextEvaluationCriterion(
    val criterionId: String,
    val positiveSignals: List<String>,
    val negativeSignals: List<String>,
    val metadata: Map<String, JsonElement>
) : Validatable {

    override fun validate() {
        require(criterionId.isNotBlank()) {
            "Criterion ID must not be blank."
        }

        require(positiveSignals.none { it.isBlank() }) {
            "Positive signals must not contain blank entries."
        }

        require(negativeSignals.none { it.isBlank() }) {
            "Negative signals must not contain blank entries."
        }

        require(metadata.keys.none { it.isBlank() }) {
            "Metadata keys must not be blank."
        }
    }
}