package org.molokosoft.decisionengine.ai.v1.clients

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import org.json.JSONArray
import org.json.JSONObject
import org.molokosoft.decisionengine.routes.api.v1.articles.model.dto.DailyArticle
import org.molokosoft.decisionengine.routes.api.v1.criteria.model.dto.CriterionSuggestion
import org.molokosoft.decisionengine.routes.api.v1.decision.model.dto.DecisionAnalysisResult
import org.molokosoft.decisionengine.routes.api.v1.decision.model.dto.SafetyClassification
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizJsonSchema
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizResult
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluation
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationJsonSchema
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationResult
import org.molokosoft.decisionengine.routes.api.v1.security.model.dto.PromptReconnaissanceResult

class OpenAiClient(
    private val client: OkHttpClient
) : AiClient {

    private fun createOpenAiRequestBody(
         systemPrompt: String,
         prompt: String,
         temperature: Double,
         model: String,
         responseFormat: JSONObject? = null
    ): RequestBody {

        val mediaType = "application/json; charset=utf-8".toMediaType()

        val systemPrompt = JSONObject().apply {
            put("role", "system")
            put("content", systemPrompt)
        }

        val userPrompt = JSONObject().apply {
            put("role", "user")
            put("content", prompt)
        }

        val promptsArray = JSONArray().apply {
            put(systemPrompt)
            put(userPrompt)
        }

        val jsonRequestBody = JSONObject().apply {
            put("model", model)
            put("messages", promptsArray)
            put("temperature", temperature)

            responseFormat?.let {
                put("response_format", it)
            }

        }.toString().toRequestBody(mediaType)

        return jsonRequestBody
    }

    private fun createStructuredOutputFormat(
        name: String,
        schema: JSONObject
    ): JSONObject {

        return JSONObject().apply {
            put("type", "json_schema")

            put("json_schema", JSONObject().apply {
                put("name", name)
                put("strict", true)
                put("schema", schema)
            })
        }
    }


    private suspend fun requestOpenAi(
        systemPrompt: String,
        prompt: String,
        temperature: Double,
        model: String,
        responseFormat: JSONObject? = null
    ): String? = withContext(Dispatchers.IO) {

        val requestBody = createOpenAiRequestBody(
            systemPrompt = systemPrompt,
            prompt = prompt,
            temperature = temperature,
            model = model,
            responseFormat = responseFormat
        )

        val request = Request.Builder()
            .url("https://api.openai.com/v1/chat/completions")
            .addHeader("Content-Type", "application/json")
            .addHeader(
                "Authorization",
                System.getenv("OPENAI_KEY")
            )
            .post(requestBody)
            .build()

        try {
            client.newCall(request).execute().use { response ->

                val responseBody =
                    response.body?.string() ?: ""

                if (!response.isSuccessful) {
                    return@withContext null
                }

                val responseJson =
                    JSONObject(responseBody)

                val message = responseJson
                    .getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")

                if (message.has("refusal") &&
                    !message.isNull("refusal")
                ) {
                    return@withContext null
                }

                val choice = responseJson
                    .getJSONArray("choices")
                    .getJSONObject(0)

                if (choice.optString("finish_reason") != "stop") {
                    return@withContext null
                }

                val content = message.optString("content")
                println("OpenAI Response: $content")
                return@withContext content.takeIf { it.isNotBlank() }
            }

        } catch (e: Exception) {
            e.printStackTrace()
            return@withContext null
        }
    }


    override suspend fun analyze(systemPrompt: String, prompt: String): DecisionAnalysisResult? {

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4"
            ) ?: return null

        return try {
            Json.decodeFromString<DecisionAnalysisResult>(content)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun suggest(systemPrompt: String, prompt: String): List<CriterionSuggestion>? {

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4-mini"
            ) ?: return null

        return try {
            Json.decodeFromString<List<CriterionSuggestion>>(content)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun dailyArticle(systemPrompt: String, prompt: String): DailyArticle? {

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4"
            ) ?: return null

        return try {
            Json.decodeFromString<DailyArticle>(content)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun safetyClassification(systemPrompt: String, prompt: String): SafetyClassification? {

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4-nano"
            ) ?: return null

        return try {
            Json.decodeFromString<SafetyClassification>(content)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun promptReconnaissance(systemPrompt: String, prompt: String): PromptReconnaissanceResult? {

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4-nano"
            ) ?: return null

        return try {
            Json.decodeFromString<PromptReconnaissanceResult>(content)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun generateQuiz(systemPrompt: String, prompt: String): QuizResult? {

        val responseFormat = createStructuredOutputFormat(
            name = "quiz_result",
            schema = QuizJsonSchema.schema
        )

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4",
                responseFormat = responseFormat
            ) ?: return null

        return try {
            val quizJson = Json {
                ignoreUnknownKeys = true
                isLenient = false
                explicitNulls = false
            }

            quizJson.decodeFromString<QuizResult>(content)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun evaluateQuizText(systemPrompt: String, prompt: String): QuizTextEvaluationResult? {

        val responseFormat = createStructuredOutputFormat(
            name = "quiz_text_evaluation",
            schema = QuizTextEvaluationJsonSchema.schema
        )

        val content =
            requestOpenAi(
                systemPrompt = systemPrompt,
                prompt = prompt,
                temperature = 0.2,
                model = "gpt-5.4-mini",
                responseFormat = responseFormat
            ) ?: return null

        return try {
            val quizJson = Json {
                ignoreUnknownKeys = true
                isLenient = false
                explicitNulls = false
            }

            quizJson.decodeFromString<QuizTextEvaluationResult>(content)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}