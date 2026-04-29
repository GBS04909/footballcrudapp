package com.example.footballcrudapp.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidationErrors(MethodArgumentNotValidException ex) {
        log.warn("[GlobalExceptionHandler] Validation error: {}", ex.getMessage());
        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", 400);
        response.put("error", "Validation Failed");
        response.put("errors", fieldErrors);
        return response;
    }

    @ExceptionHandler(FootballCrudException.InvalidLeaguePosition.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleInvalidLeaguePosition(FootballCrudException.InvalidLeaguePosition ex) {
        log.warn("[GlobalExceptionHandler] InvalidLeaguePosition: {}", ex.getMessage());
        return buildResponse(400, "Invalid League Position", ex.getMessage());
    }

    @ExceptionHandler(FootballCrudException.StadiumCapacityTooSmall.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleStadiumCapacity(FootballCrudException.StadiumCapacityTooSmall ex) {
        log.warn("[GlobalExceptionHandler] StadiumCapacityTooSmall: {}", ex.getMessage());
        return buildResponse(400, "Stadium Too Small", ex.getMessage());
    }

    @ExceptionHandler(FootballCrudException.PlayerNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handlePlayerNotFound(FootballCrudException.PlayerNotFound ex) {
        log.error("[GlobalExceptionHandler] PlayerNotFound: {}", ex.getMessage());
        return buildResponse(404, "Player Not Found", ex.getMessage());
    }

    @ExceptionHandler(FootballCrudException.TeamNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleTeamNotFound(FootballCrudException.TeamNotFound ex) {
        log.error("[GlobalExceptionHandler] TeamNotFound: {}", ex.getMessage());
        return buildResponse(404, "Team Not Found", ex.getMessage());
    }

    @ExceptionHandler(FootballCrudException.PlayerAlreadyExists.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handlePlayerAlreadyExists(FootballCrudException.PlayerAlreadyExists ex) {
        log.warn("[GlobalExceptionHandler] PlayerAlreadyExists: {}", ex.getMessage());
        return buildResponse(409, "Player Already Exists", ex.getMessage());
    }

    @ExceptionHandler(FootballCrudException.TeamAlreadyExists.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleTeamAlreadyExists(FootballCrudException.TeamAlreadyExists ex) {
        log.warn("[GlobalExceptionHandler] TeamAlreadyExists: {}", ex.getMessage());
        return buildResponse(409, "Team Already Exists", ex.getMessage());
    }

    @ExceptionHandler(FootballCrudException.ManagerAlreadyAssigned.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleManagerAlreadyAssigned(FootballCrudException.ManagerAlreadyAssigned ex) {
        log.warn("[GlobalExceptionHandler] ManagerAlreadyAssigned: {}", ex.getMessage());
        return buildResponse(409, "Manager Already Assigned", ex.getMessage());
    }

    private Map<String, Object> buildResponse(int status, String error, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", status);
        response.put("error", error);
        response.put("message", message);
        return response;
    }
}

