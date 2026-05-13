package com.resumegenerator.common.exception;

public record ValidationError(String field, String message) {
}
