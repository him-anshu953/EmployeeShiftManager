package com.EmployeeShiftManager.controller;

import com.EmployeeShiftManager.model.Shift;
import com.EmployeeShiftManager.model.User;
import com.EmployeeShiftManager.repository.ShiftRepository;
import com.EmployeeShiftManager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/shifts")
public class ShiftController {

    @Autowired
    private ShiftRepository shiftRepo;

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/assign")
    public Shift assignShift(@RequestParam Long userId,
                             @RequestParam String start,
                             @RequestParam String end) {
        User emp = userRepo.findById(userId).orElseThrow();
        Shift shift = new Shift();
        shift.setEmployee(emp);
        shift.setStartTime(LocalDateTime.parse(start));
        shift.setEndTime(LocalDateTime.parse(end));
        return shiftRepo.save(shift);
    }

    @GetMapping("/employee/{id}")
    public List<Shift> getShifts(@PathVariable Long id) {
        return shiftRepo.findByEmployeeId(id);
    }
}
