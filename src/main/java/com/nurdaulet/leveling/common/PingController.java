package com.nurdaulet.leveling.common;

import java.time.LocalDateTime;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class PingController {
    @GetMapping("/api/ping")
    public PingResponse getPing(){
        return new PingResponse("OK", LocalDateTime.now());
    }
}
