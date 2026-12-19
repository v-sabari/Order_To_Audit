package com.sabari.orderaudit.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/admin/ping")
    public String admingPing(){
        return "admin ok";
    }

    @PreAuthorize(("hasRole('SALESMAN')"))
    @GetMapping("/api/sales/ping")
    public String salesPing(){
        return "salesman ok";
    }

    @PreAuthorize("hasRole('PRODUCTION')")
    @GetMapping("/api/production/ping")
    public String productionPing(){
        return "production ok";
    }

}
