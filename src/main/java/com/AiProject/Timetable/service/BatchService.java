package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Batch;
import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.repository.BatchRepository;
import com.AiProject.Timetable.repository.DivisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatchService {

    @Autowired
    private BatchRepository batchRepo;

    @Autowired
    private DivisionRepository divisionRepo;

    public List<Batch> getAllBatches() {
        return batchRepo.findAll();
    }

    public List<Batch> getBatchesByDivision(Long divisionId) {
        return batchRepo.findByDivisionId(divisionId);
    }

    public Batch getBatchById(Long id) {
        return batchRepo.findById(id).orElse(null);
    }

    public Batch saveBatch(Batch batch) {
        if (batch.getDivision() != null && batch.getDivision().getId() != null) {
            Division div = divisionRepo.findById(batch.getDivision().getId())
                    .orElseThrow(() -> new RuntimeException("Division not found with id: " + batch.getDivision().getId()));
            batch.setDivision(div); // attach managed division
        }
        return batchRepo.save(batch);
    }

    public void deleteBatch(Long id) {
        batchRepo.deleteById(id);
    }
}
