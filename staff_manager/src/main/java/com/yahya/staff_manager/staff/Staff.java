package com.yahya.staff_manager.staff;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

@Entity(name = "Staff")
@Table(name = "staff")
public class Staff {

    @NotBlank(message = "staff name con not be blank")
    @Column(
            name = "staff_name",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String staffName ;

    @NotBlank(message = "staff title con not be blank")
    @Column(
            name = "staff_title",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String staffTitle;
    @Column(
            name = "staff_salary",
            nullable = false
    )
    private double staffSalary;
    @Id
    @Column(name = "id")
    private String id;

    public Staff(String staffName, String staffTitle, double staffSalary) {
        this.staffName = staffName;
        this.staffTitle = staffTitle;
        this.staffSalary = staffSalary;
        this.id = UUID.randomUUID().toString();

    }

    public Staff() {
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return staffName;
    }

    public void setName(String staffName) {
        this.staffName = staffName;
    }

    public String getStaffTitle() {
        return staffTitle;
    }

    public void setStaffTitle(String staffTitle) {
        this.staffTitle = staffTitle;
    }

    public double getStaffSalary() {
        return staffSalary;
    }

    public void setStaffSalary(double staffSalary) {
        this.staffSalary = staffSalary;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "name='" + staffName + '\'' +
                ", staffTitle='" + staffTitle + '\'' +
                ", staffSalary=" + staffSalary +
                ", id='" + id + '\'' +
                '}';
    }
}
