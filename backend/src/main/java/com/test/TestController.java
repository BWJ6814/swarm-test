package com.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class TestController {

    @Autowired
    private DiagnoseRepository repository;

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/api/diagnose")
    public ResponseEntity<DiagnoseResult> diagnose() {
        try {
            // Call ai-manager
            String managerUrl = "http://ai-manager:8000/hello";
            ResponseEntity<Map> managerResponse = restTemplate.getForEntity(managerUrl, Map.class);
            String managerAiResponse = managerResponse.getBody().toString();

            // Call ai-worker
            String workerUrl = "http://ai-worker:8000/hello";
            ResponseEntity<Map> workerResponse = restTemplate.getForEntity(workerUrl, Map.class);
            String workerAiResponse = workerResponse.getBody().toString();

            // Save to DB
            DiagnoseResult result = new DiagnoseResult();
            result.setManagerAiResponse(managerAiResponse);
            result.setWorkerAiResponse(workerAiResponse);
            repository.save(result);

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/api/history")
    public ResponseEntity<List<DiagnoseResult>> history() {
        List<DiagnoseResult> results = repository.findAll();
        results.sort((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()));
        return ResponseEntity.ok(results);
    }

    @GetMapping("/actuator/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }
}