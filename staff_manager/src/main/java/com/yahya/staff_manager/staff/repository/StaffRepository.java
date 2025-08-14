package com.yahya.staff_manager.staff.repository;
import com.yahya.staff_manager.staff.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String> {

}
