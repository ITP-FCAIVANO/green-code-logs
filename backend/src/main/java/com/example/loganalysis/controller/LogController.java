package com.example.loganalysis.controller;

import com.example.loganalysis.model.LogEntry;
import com.example.loganalysis.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping
    public List<LogEntry> getAllLogs() {
        return logService.getAllLogs();
    }
}