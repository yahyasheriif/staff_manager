package com.yahya.staff_manager.staff.service;
import com.yahya.staff_manager.staff.Staff;
import com.yahya.staff_manager.staff.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StaffService {
    @Autowired
    StaffRepository staffRepository ;
    public List<Staff> findAll() {
        return staffRepository.findAll();
    }
    public Staff findById(String id) {
        return staffRepository.findById(id).orElse(new  Staff());
    }
    public void submit(Staff staff) {
        staffRepository.save(staff);
    }
    public void delete(String id) {
        staffRepository.deleteById(id);
    }

    public void update(Staff staff){
        if(staffRepository.existsById(staff.getId())) {
            staffRepository.save(staff);
        } else {
            throw new RuntimeException("Staff not found");
        }
    }
}
