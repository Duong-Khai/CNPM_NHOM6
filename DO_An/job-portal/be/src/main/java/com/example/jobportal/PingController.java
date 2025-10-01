package com.example.jobportal;

import org.springframework.web.bind.annotation.*;

@RestController
public class PingController {
  @GetMapping("/api/ping")
  public String ping(){ return "sẵn sàng"; }
}
