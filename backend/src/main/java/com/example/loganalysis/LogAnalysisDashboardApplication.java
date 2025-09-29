package com.example.loganalysis;

import com.example.loganalysis.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LogAnalysisDashboardApplication implements CommandLineRunner {

    @Autowired
    private LogService logService;

    public static void main(String[] args) {
        SpringApplication.run(LogAnalysisDashboardApplication.class, args);
    }

    @Override
    public void run(String... args) {
        logService.loadLogsFromCsv("src/main/resources/logs.csv");
    }
}