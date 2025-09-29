package com.example.loganalysis.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class LogEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;
    private String logLevel;
    private String source;
    private String message;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getLogLevel() { return logLevel; }
    public void setLogLevel(String logLevel) { this.logLevel = logLevel; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public void setTimestamp(String timestampString) {
        // Maneja formato con 'Z' (UTC) o sin zona
        if (timestampString.endsWith("Z")) {
            this.timestamp = java.time.OffsetDateTime.parse(timestampString).toLocalDateTime();
        } else {
            this.timestamp = java.time.LocalDateTime.parse(timestampString);
        }
    }
}

