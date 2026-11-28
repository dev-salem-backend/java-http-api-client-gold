package org.example.API;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GoldResponseTest {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldDeserializeValidGoldJson() throws Exception {
        String json = """
                {
                  "metal": "XAU",
                  "currency": "USD",
                  "price": 2650.45,
                  "low_price": 2638.10,
                  "high_price": 2655.80
                }
                """;

        GoldResponse response = objectMapper.readValue(json, GoldResponse.class);

        assertNotNull(response);
        assertEquals("XAU", response.metal());
        assertEquals("USD", response.currency());
        assertEquals(2650.45, response.price());
        assertEquals(2638.10, response.lowPrice());
        assertEquals(2655.80, response.highPrice());
    }

}