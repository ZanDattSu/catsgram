package com.zandatsu.catsgram.controllers;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/cats")
public class CatsInteractionController {

    private int happiness = 0;

    @GetMapping("/converse")
    public Map<String, String> converse() {
        happiness++;
        return Map.of("talk", "May");
    }

    @GetMapping("/pet")
    public Map<String, String> pet(@RequestParam(required = false) final Integer count) {
        if (count == null) throw new IncorrectCountException("Параметр count равен null.");
        if (count < 0) throw new IncorrectCountException("Параметр count имеет отрицательное значение");

        happiness += count;
        return Map.of("talk", "Myppp. ".repeat(count));
    }

    @GetMapping("/feed")
    public Map<String, Integer> notImplemented() {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, "Метод /feed ещё не реализован");
    }
}

@RestControllerAdvice("com.github.ZanDattSu.catsgram.controllers")
class ErrorHandler {

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleIncorrectCount(final IncorrectCountException e) {
        return new ErrorResponse("Ошибка с параметром count", e.getMessage());
    }
}

@Getter
@AllArgsConstructor
class ErrorResponse {
    private String error;
    private String description;

}

class IncorrectCountException extends RuntimeException {

    public IncorrectCountException(String message) {
        super(message);
    }
}

