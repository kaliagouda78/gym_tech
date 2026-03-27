package com.gymtech.controller;

import com.gymtech.entity.Attendance;
import com.gymtech.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @PostMapping("/checkin")
    public Attendance checkIn(@RequestBody Attendance attendance) {
        attendance.setDate(LocalDate.now());
        attendance.setCheckInTime(LocalTime.now());
        return attendanceRepository.save(attendance);
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }
}