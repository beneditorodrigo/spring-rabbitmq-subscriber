package com.rmq.subscriber.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class QueueMessage {
    @JsonProperty("keyOne")
    private String keyOne;
    @JsonProperty("keyTwo")
    private String keyTwo;
}
