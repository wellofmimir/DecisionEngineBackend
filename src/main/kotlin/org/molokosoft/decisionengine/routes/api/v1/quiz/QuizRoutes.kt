package org.molokosoft.decisionengine.routes.api.v1.quiz

import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.plugins.ratelimit.RateLimitName
import io.ktor.server.plugins.ratelimit.rateLimit
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import org.molokosoft.decisionengine.authentication.AuthenticationNames

import org.molokosoft.decisionengine.extensions.receiveValidated
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizRequest
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizTextEvaluationRequest
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.response.QuizResponse
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.response.QuizTextEvaluationResponse
import org.molokosoft.decisionengine.routes.model.ApiError
import org.molokosoft.decisionengine.routes.model.ApiResponse
import org.molokosoft.decisionengine.services.quiz.QuizService

fun Route.quizRoutes(
    quizService: QuizService
) {
    route("/quiz") {
        rateLimit(RateLimitName("quiz")) {
            post("/generate") {
                val request = call.receiveValidated<QuizRequest>()
                val result = quizService.generate(request)

                if (result == null) {
                    call.respond(
                        status = HttpStatusCode.InternalServerError,
                        message = ApiResponse(
                            success = false,
                            data = ApiError(
                                code = HttpStatusCode.InternalServerError.toString(),
                                message = "Internal server error."
                            )
                        )
                    )

                    return@post
                }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = ApiResponse(
                        success = true,
                        data = QuizResponse(
                            result = result
                        )
                    )
                )
            }

            post("/textevaluation") {
                val request = call.receiveValidated<QuizTextEvaluationRequest>()
                val result = quizService.evaluateText(request)

                if (result == null) {
                    call.respond(
                        status = HttpStatusCode.InternalServerError,
                        message = ApiResponse(
                            success = false,
                            data = ApiError(
                                code = HttpStatusCode.InternalServerError.toString(),
                                message = "Internal server error."
                            )
                        )
                    )

                    return@post
                }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = ApiResponse(
                        success = true,
                        data = QuizTextEvaluationResponse(
                            evaluations = result
                        )
                    )
                )
            }
        }
    }
}
