package org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationCriterion
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationQuestion
import org.molokosoft.decisionengine.routes.model.Validatable

@Serializable
data class QuizTextEvaluationRequest(
    val question: QuizTextEvaluationQuestion,
    val answer: String,
    val criteria: List<QuizTextEvaluationCriterion>
) : Validatable {

    override fun validate() {
        require(question.id.isNotBlank()) {
            "Question ID must not be blank."
        }

        require(question.question.isNotBlank()) {
            "Question text must not be blank."
        }

        require(answer.isNotBlank()) {
            "Answer must not be blank."
        }

        require(criteria.isNotEmpty()) {
            "At least one criterion must be provided."
        }

        criteria.forEach { criterion ->
            require(criterion.criterionId.isNotBlank()) {
                "Criterion ID must not be blank."
            }

            require(criterion.positiveSignals.none { it.isBlank() }) {
                "Positive signals must not contain blank entries."
            }

            require(criterion.negativeSignals.none { it.isBlank() }) {
                "Negative signals must not contain blank entries."
            }

            require(criterion.metadata.keys.none { it.isBlank() }) {
                "Metadata keys must not be blank."
            }

            require(criterion.metadata.values.none { it.toString().isBlank() }) {
                "Metadata values must not be blank."
            }
        }
    }
}