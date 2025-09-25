package com.EmployeeShiftManager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EmployeeShiftManager.model.Shift;

public interface ShiftRepository extends JpaRepository<Shift, Long> {
    List<Shift> findByEmployeeId(Long employeeId);
}
