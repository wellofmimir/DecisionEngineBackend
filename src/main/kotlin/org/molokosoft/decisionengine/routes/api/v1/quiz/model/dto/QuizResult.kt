
package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

@Serializable
data class QuizResult(
    val quizId: String,
    val decisionId: String,
    val title: String,
    val description: String,
    val criteria: List<GeneratedCriterion>,
    val questions: List<QuizQuestion>
)

@Serializable
data class GeneratedCriterion(
    val id: String,
    val name: String,
    val description: String,
    val initialWeight: Int = 5
)

@Serializable
data class QuizQuestion(
    val id: String,
    val type: QuizQuestionType,
    val title: String,
    val question: String,
    val criteria: List<QuizCriterionImpact>,
    val config: JsonObject
)

@Serializable
enum class QuizQuestionType {
    SLIDER,
    YES_NO,
    MULTIPLE_CHOICE,
    ARRANGE,
    TEXT_INPUT
}

@Serializable
data class QuizCriterionImpact(
    val criterionId: String,
    val impactRules: JsonElement
)

@Serializable
data class QuizAnswer(
    val questionId: String,
    val type: QuizQuestionType,
    val value: JsonElement
)

// SLIDER

@Serializable
data class SliderConfig(
    val min: Int,
    val max: Int,
    val step: Int,
    val minLabel: String,
    val maxLabel: String
)

@Serializable
data class SliderImpactRule(
    val condition: SliderCondition,
    val delta: Int
)

@Serializable
data class SliderCondition(
    val min: Int,
    val max: Int
)

// YES_NO

@Serializable
data class YesNoConfig(
    val yesLabel: String,
    val noLabel: String
)

@Serializable
data class YesNoImpactRule(
    val answer: String,
    val delta: Int
)

// MULTIPLE_CHOICE

@Serializable
data class MultipleChoiceConfig(
    val selectionMode: SelectionMode,
    val answers: List<MultipleChoiceAnswer>
)

@Serializable
data class MultipleChoiceAnswer(
    val id: String,
    val label: String
)

@Serializable
enum class SelectionMode {
    SINGLE,
    MULTIPLE
}

@Serializable
data class MultipleChoiceImpactRule(
    val answer: String,
    val delta: Int
)

// ARRANGE

@Serializable
data class ArrangeConfig(
    val rankingMode: RankingMode,
    val items: List<ArrangeItem>
)

@Serializable
data class ArrangeItem(
    val id: String,
    val label: String,
    val criterionId: String
)

@Serializable
enum class RankingMode {
    ALL_ITEMS
}

@Serializable
data class ArrangeImpactRule(
    val rank: Int,
    val delta: Int
)

// TEXT_INPUT

@Serializable
data class TextInputConfig(
    val placeholder: String,
    val minLength: Int,
    val maxLength: Int
)

@Serializable
data class TextInputImpactRules(
    val positiveSignals: List<String>,
    val negativeSignals: List<String>,
    val allowedDelta: AllowedDelta,
    val evaluationMode: String
)

@Serializable
data class AllowedDelta(
    val min: Int,
    val max: Int
)
