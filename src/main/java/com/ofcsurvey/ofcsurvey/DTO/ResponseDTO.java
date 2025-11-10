package com.ofcsurvey.ofcsurvey.DTO;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({ "data", "success", "message" })
public class ResponseDTO<T> {
	private T data;
    private boolean success;
    private String message;
    
}

