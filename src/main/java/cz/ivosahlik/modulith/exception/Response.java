package cz.ivosahlik.modulith.exception;

import org.springframework.http.HttpStatus;

public record Response(String message, HttpStatus status) {
}
