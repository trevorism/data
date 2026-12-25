package com.trevorism.data.error

import com.google.gson.JsonSyntaxException
import com.trevorism.data.DataUtils
import com.trevorism.http.util.InvalidRequestException
import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import io.micronaut.http.annotation.Produces
import io.micronaut.http.server.exceptions.ExceptionHandler
import jakarta.inject.Singleton
import org.slf4j.Logger
import org.slf4j.LoggerFactory

@Produces
@Singleton
class DownstreamRequestExceptionHandler implements ExceptionHandler<InvalidRequestException, HttpResponse> {

    private static final Logger log = LoggerFactory.getLogger(DownstreamRequestExceptionHandler)

    @Override
    HttpResponse handle(HttpRequest request, InvalidRequestException exception) {
        int status = exception.statusCode
        if (status < 400 || status >= 500) {
            log.error("Downstream request failed with status ${status}", exception)
            return HttpResponse.serverError([message: HttpStatus.INTERNAL_SERVER_ERROR.reason])
        }
        HttpStatus downstreamStatus = HttpStatus.valueOf(status)
        log.info("Downstream refused ${request?.path} with status ${status}")
        return HttpResponse.status(downstreamStatus).body([message: downstreamMessage(exception, downstreamStatus)])
    }

    private static String downstreamMessage(InvalidRequestException exception, HttpStatus downstreamStatus) {
        String body = exception.responseBody
        if (!body) {
            return downstreamStatus.reason
        }
        try {
            Map parsed = DataUtils.gson.fromJson(body, Map)
            return parsed?.message ?: body
        } catch (JsonSyntaxException ignored) {
            return body
        }
    }
}
