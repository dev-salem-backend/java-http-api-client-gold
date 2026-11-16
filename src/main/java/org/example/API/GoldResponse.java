package org.example.API;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GoldResponse(
        double price ,
        @JsonProperty("low_price")
        double lowPrice ,
        @JsonProperty("high_price")
        double highPrice ,
        String currency ,
        String metal
) {
}
