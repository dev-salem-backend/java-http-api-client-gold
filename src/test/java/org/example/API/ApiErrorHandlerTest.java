package org.example.API;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApiErrorHandlerTest {
    @Test
    public void errorHandlerTest() {
        ApiErrorHandler apiErrorHandler = new ApiErrorHandler();
        String message = apiErrorHandler.errorHandler(400);
        assertNotNull(message);
        assertFalse(message.isEmpty());
    }

}