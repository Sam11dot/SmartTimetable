package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Batch;
import com.AiProject.Timetable.service.BatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/batches")

public class BatchController {

    @Autowired
    private BatchService batchService;

    @GetMapping
    public List<Batch> getAllBatches() {
        return batchService.getAllBatches();
    }

    @GetMapping("/division/{divisionId}")
    public List<Batch> getBatchesByDivision(@PathVariable Long divisionId) {
        return batchService.getBatchesByDivision(divisionId);
    }

    @GetMapping("/{id}")
    public Batch getBatchById(@PathVariable Long id) {
        return batchService.getBatchById(id);
    }

    @PostMapping
    public Batch createBatch(@RequestBody Batch batch) {
        return batchService.saveBatch(batch);
    }

    @PutMapping("/{id}")
    public Batch updateBatch(@PathVariable Long id, @RequestBody Batch batch) {
        Batch existing = batchService.getBatchById(id);
        if(existing != null){
            existing.setBatchName(batch.getBatchName());
            existing.setDivision(batch.getDivision());
            return batchService.saveBatch(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteBatch(@PathVariable Long id) {
        batchService.deleteBatch(id);
        return "Batch deleted successfully";
    }
}
