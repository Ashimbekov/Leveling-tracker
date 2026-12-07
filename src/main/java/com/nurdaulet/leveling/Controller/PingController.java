package com.nurdaulet.leveling.Controller;

import java.sql.Time;
import java.time.LocalDateTime;

import javax.xml.crypto.Data;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class PingController {
    @GetMapping("/api/ping")
    public PingResponse getPing(){
        return new PingResponse("OK", LocalDateTime.now());
    }
}
