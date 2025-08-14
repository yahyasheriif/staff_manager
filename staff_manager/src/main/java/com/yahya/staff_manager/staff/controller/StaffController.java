package com.yahya.staff_manager.staff.controller;
import com.yahya.staff_manager.staff.Staff;
import com.yahya.staff_manager.staff.service.StaffService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StaffController {
    @Autowired
    StaffService staffService ;
    @GetMapping("/getallstaff")
    public List<Staff> getAllStaff(){
        return staffService.findAll();
    }
    @PostMapping("/createstaff")
    public void createStaff(@Valid @RequestBody Staff staff){
        staffService.submit(staff);
    }

    @PutMapping("/updatestaff/{id}")
    public void updateStaff(@PathVariable String id, @Valid @RequestBody Staff staff){
        staff.setId(id);
        staffService.update(staff);
    }

    @DeleteMapping("/deletestaff/{id}")
    public void deleteStaff(@PathVariable String id){
        staffService.delete(id);
    }
}
