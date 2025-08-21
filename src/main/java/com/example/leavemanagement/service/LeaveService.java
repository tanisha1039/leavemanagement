package com.example.leavemanagement.service;

import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.repository.EmployeeRepository;
import com.example.leavemanagement.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaveRepo;
    private final EmployeeRepository empRepo;

    public LeaveService(LeaveRequestRepository leaveRepo, EmployeeRepository empRepo) {
        this.leaveRepo = leaveRepo;
        this.empRepo = empRepo;
    }

    public List<LeaveRequest> findAll() {
        return leaveRepo.findAll();
    }

    public List<Employee> findAllEmployees() {
        return empRepo.findAll();
    }

    @Transactional
    public LeaveRequest applyLeave(Long employeeId, String reason,
                                   java.time.LocalDate start, java.time.LocalDate end) {
        Employee emp = empRepo.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + employeeId));
        LeaveRequest lr = new LeaveRequest();
        lr.setEmployee(emp);
        lr.setReason(reason);
        lr.setStartDate(start);
        lr.setEndDate(end);
        lr.setStatus("PENDING");
        return leaveRepo.save(lr);
    }

    @Transactional
    public void approve(Long id) {
        LeaveRequest lr = leaveRepo.findById(id).orElseThrow();
        lr.setStatus("APPROVED");
        leaveRepo.save(lr);
    }

    @Transactional
    public void deny(Long id) {
        LeaveRequest lr = leaveRepo.findById(id).orElseThrow();
        lr.setStatus("DENIED");
        leaveRepo.save(lr);
    }
}
