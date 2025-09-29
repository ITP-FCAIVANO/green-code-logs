package com.example.loganalysis.service;

import com.example.loganalysis.model.LogEntry;
import com.example.loganalysis.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class LogService {

    @Autowired
    private LogRepository logRepository;

    public List<LogEntry> getAllLogs() {
        return logRepository.findAll();
    }

    @Transactional
    public void loadLogsFromCsv(String filePath) {
        List<LogEntry> logEntries = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; // Saltar encabezado
                    continue;
                }
                String[] values = line.split(",");
                if (values.length < 4) continue; // Validación básica
                LogEntry logEntry = new LogEntry();
                logEntry.setTimestamp(values[0]);
                logEntry.setLogLevel(values[1]);
                logEntry.setSource(values[2]);
                logEntry.setMessage(values[3]);
                logEntries.add(logEntry);
            }
            logRepository.saveAll(logEntries); // Batch insert
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}