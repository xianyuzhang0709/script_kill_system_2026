package com.example.scriptkill.controller;

import com.example.scriptkill.entity.Script;
import com.example.scriptkill.service.ScriptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/script")
@CrossOrigin(origins = "*")
public class ScriptController {

    @Autowired
    private ScriptService scriptService;

    @GetMapping("/list")
    public Map<String, Object> getScripts() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Script> scripts = scriptService.getAllScripts();
            result.put("code", 200);
            result.put("data", scripts);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getScript(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Script script = scriptService.getScriptById(id);
            result.put("code", 200);
            result.put("data", script);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PostMapping("/create")
    public Map<String, Object> createScript(@RequestBody Script script) {
        Map<String, Object> result = new HashMap<>();
        try {
            Script created = scriptService.createScript(script);
            result.put("code", 200);
            result.put("message", "创建成功");
            result.put("data", created);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }
}