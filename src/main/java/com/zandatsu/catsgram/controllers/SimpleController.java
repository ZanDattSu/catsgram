package com.zandatsu.catsgram.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class SimpleController {

    @GetMapping("/home")
    public String homePage() {
        log.info("Пришел /GET запрос на эндпоинт /home");
        return "Котограмм";
    }

}
