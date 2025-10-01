package com.example.jobportal.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/debug")
public class DebugController {

  @GetMapping("/me")
  public Map<String, Object> me(Authentication auth){
    Map<String, Object> res = new HashMap<>();
    res.put("authenticated", auth != null);
    res.put("name", auth != null ? auth.getName() : null);
    return res;
  }

  @PostMapping("/echo")
  public Map<String, Object> echo(@RequestBody Map<String, Object> body){
    Map<String, Object> res = new HashMap<>();
    res.put("ok", true);
    res.put("body", body);
    return res;
  }
}
