package com.example.demo.controller;

import com.example.demo.model.Record;
import com.example.demo.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
@CrossOrigin(origins = "*")  // Allow requests from any frontend (React, Angular, etc.)
public class RecordController {

    @Autowired
    private RecordService recordService;

    // GET all records
    // URL: GET http://localhost:8080/api/records
    @GetMapping
    public ResponseEntity<List<Record>> getAllRecords() {
        List<Record> records = recordService.getAllRecords();
        return ResponseEntity.ok(records);
    }

    // GET record by ID
    // URL: GET http://localhost:8080/api/records/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Record> getRecordById(@PathVariable Long id) {
        return recordService.getRecordById(id)
                .map(record -> ResponseEntity.ok(record))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Create a new record
    // URL: POST http://localhost:8080/api/records
    // Body: { "name": "John", "status": "Active", "date": "2024-01-15" }
    @PostMapping
    public ResponseEntity<Record> createRecord(@RequestBody Record record) {
        Record savedRecord = recordService.saveRecord(record);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRecord);
    }

    // PUT - Update existing record
    // URL: PUT http://localhost:8080/api/records/{id}
    // Body: { "name": "Jane", "status": "Inactive", "date": "2024-02-20" }
    @PutMapping("/{id}")
    public ResponseEntity<Record> updateRecord(@PathVariable Long id, @RequestBody Record record) {
        try {
            Record updated = recordService.updateRecord(id, record);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE - Delete a record
    // URL: DELETE http://localhost:8080/api/records/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRecord(@PathVariable Long id) {
        recordService.deleteRecord(id);
        return ResponseEntity.ok("Record deleted successfully with id: " + id);
    }

}
