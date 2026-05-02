package com.example.demo.service;

import com.example.demo.model.Record;
import com.example.demo.repository.RecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecordService {

    @Autowired
    private RecordRepository recordRepository;

    // Get all records
    public List<Record> getAllRecords() {
        return recordRepository.findAll();
    }

    // Get record by ID
    public Optional<Record> getRecordById(Long id) {
        return recordRepository.findById(id);
    }

    // Save / Create a new record
    public Record saveRecord(Record record) {
        return recordRepository.save(record);
    }

    // Update existing record
    public Record updateRecord(Long id, Record updatedRecord) {
        return recordRepository.findById(id).map(existing -> {
            existing.setName(updatedRecord.getName());
            existing.setStatus(updatedRecord.getStatus());
            existing.setDate(updatedRecord.getDate());
            return recordRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
    }

    // Delete record by ID
    public void deleteRecord(Long id) {
        recordRepository.deleteById(id);
    }

}
