package com.example.eldercare.controller;

import com.example.eldercare.entity.DailyRecord;
import com.example.eldercare.entity.DietRecord;
import com.example.eldercare.service.DailyRecordService;
import com.example.eldercare.service.DietRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/daily-records")
public class DailyRecordController {

    @Autowired
    private DailyRecordService dailyRecordService;

    @Autowired
    private DietRecordService dietRecordService;

    @GetMapping("/elderly/{elderlyId}")
    public List<DailyRecord> getDailyRecordsByElderlyId(@PathVariable Long elderlyId) {
        return dailyRecordService.getDailyRecordsByElderlyId(elderlyId);
    }

    @GetMapping("/date/{date}")
    public List<DailyRecord> getDailyRecordsByDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return dailyRecordService.getDailyRecordsByDate(date);
    }

    @PostMapping
    public DailyRecord createDailyRecord(@RequestBody DailyRecord dailyRecord) {
        return dailyRecordService.createDailyRecord(dailyRecord);
    }

    @PutMapping("/{id}/status")
    public void updateDailyRecordStatus(@PathVariable Long id, @RequestParam Integer status) {
        dailyRecordService.updateDailyRecordStatus(id, status);
    }

    @GetMapping("/{dailyRecordId}/diet-records")
    public List<DietRecord> getDietRecords(@PathVariable Long dailyRecordId) {
        return dietRecordService.getDietRecordsByDailyRecordId(dailyRecordId);
    }

    @PostMapping("/{dailyRecordId}/diet-records")
    public DietRecord createDietRecord(@PathVariable Long dailyRecordId, @RequestBody DietRecord dietRecord) {
        dietRecord.setDailyRecordId(dailyRecordId);
        return dietRecordService.createDietRecord(dietRecord);
    }

    @PutMapping("/diet-records/{id}")
    public void updateDietRecord(@PathVariable Long id, @RequestBody DietRecord dietRecord) {
        dietRecord.setId(id);
        dietRecordService.updateDietRecord(dietRecord);
    }

    @DeleteMapping("/diet-records/{id}")
    public void deleteDietRecord(@PathVariable Long id) {
        dietRecordService.deleteDietRecord(id);
    }
} 