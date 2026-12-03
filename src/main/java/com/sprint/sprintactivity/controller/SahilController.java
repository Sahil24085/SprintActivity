
package com.sprint.sprintactivity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SahilController {

    @GetMapping("/sahil")
    public String getMessage() {
        return "Hello, this is Sahil!";
    }
}
