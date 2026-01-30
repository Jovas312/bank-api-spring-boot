package com.java.practicaSpring.error.dto;

public record ErrorResponse(int status, String message, long timestamp) {
}
