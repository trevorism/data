package com.trevorism.data.error

import com.trevorism.http.util.HttpResponseBodyException
import com.trevorism.http.util.InvalidRequestException
import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import org.junit.jupiter.api.Test

class DownstreamRequestExceptionHandlerTest {

    private final DownstreamRequestExceptionHandler handler = new DownstreamRequestExceptionHandler()

    @Test
    void testADownstreamForbiddenIsForwardedWithItsMessage() {
        HttpResponse response = handler.handle(null, rejectedWith(403, '{"message":"Reading every namespace is limited to platform callers"}'))

        assert HttpStatus.FORBIDDEN == response.status
        assert response.body()["message"] == "Reading every namespace is limited to platform callers"
    }

    @Test
    void testADownstreamNotFoundIsForwarded() {
        HttpResponse response = handler.handle(null, rejectedWith(404, '{"message":"Not Found"}'))

        assert HttpStatus.NOT_FOUND == response.status
        assert response.body()["message"] == "Not Found"
    }

    @Test
    void testAPlainTextDownstreamBodyIsForwardedAsTheMessage() {
        HttpResponse response = handler.handle(null, rejectedWith(409, "Item with id 1 already exists"))

        assert HttpStatus.CONFLICT == response.status
        assert response.body()["message"] == "Item with id 1 already exists"
    }

    @Test
    void testAnEmptyDownstreamBodyFallsBackToTheStatusReason() {
        HttpResponse response = handler.handle(null, rejectedWith(401, null))

        assert HttpStatus.UNAUTHORIZED == response.status
        assert response.body()["message"] == HttpStatus.UNAUTHORIZED.reason
    }

    @Test
    void testADownstreamServerErrorStaysAnInternalServerError() {
        HttpResponse response = handler.handle(null, rejectedWith(503, '{"message":"Service Unavailable"}'))

        assert HttpStatus.INTERNAL_SERVER_ERROR == response.status
    }

    @Test
    void testAFailureWithoutAResponseStaysAnInternalServerError() {
        HttpResponse response = handler.handle(null, new InvalidRequestException(new IOException("Connection reset")))

        assert HttpStatus.INTERNAL_SERVER_ERROR == response.status
        assert !response.body()["message"].contains("Connection reset")
    }

    private static InvalidRequestException rejectedWith(int status, String body) {
        return new InvalidRequestException(new HttpResponseBodyException(status, "reason", body), status)
    }
}
