package com.training.portal.Entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "training")
public class PortalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;

    @Column(name = "functional")
    @JsonProperty("Functional")
    private String Functional;
    @Column(name = "building")
    @JsonProperty("Building")
    private String Building;
    @Column(name = "No_of_faculty")
    @JsonProperty("No_of_faculty")
    private Integer No_of_faculty;
    @Column(name ="No_of_faculty_contractual" )
    @JsonProperty("No_of_faculty_contractual")
    private Integer No_of_faculty_contractual;
    @Column(name = "No_of_other_staff")
    @JsonProperty("No_of_other_staff")
    private Integer No_of_other_staff;
    @Column(name = "hostel_facility")
    @JsonProperty("Hostel_facility")
    private String Hostel_facility;
    @Column(name ="No_of_seats_in_Hostel")
    @JsonProperty("No_of_seats_in_Hostel")
    private Integer No_of_seats_in_Hostel;
    @Column(name = "Training_Halls_No")
    @JsonProperty("Training_Halls_No")
    private Integer Training_Halls_No;
    @Column(name = "training_halls_capacity")
    @JsonProperty("Training_Halls_capacity")
    private String Training_Halls_capacity;
    @Column(name = "Computer_Lab_No")
    @JsonProperty("Computer_Lab_No")
    private Integer Computer_Lab_No;
    @Column(name ="Computer_lab_capacity")
    @JsonProperty("Computer_Lab_capacity")
    private String Computer_Lab_capacity;
    @Column(name = "dining_halls_capacity")
    @JsonProperty("Dining_Halls_Capacity")
    private String Dining_Halls_Capacity;
    @Column(name = "No_Of_Kitchens")
    @JsonProperty("No_Of_Kitchens")
    private Integer No_Of_Kitchens;
    @Column(name = "Auditorium_Committee_Room_No")
    @JsonProperty("Auditorium_Committee_Room_No")
    private Integer Auditorium_Committee_Room_No;
    @Column(name = "auditorium_committee_room_capacity")
    @JsonProperty("Auditorium_Committee_Room_Capacity")
    private String Auditorium_Committee_Room_Capacity;
    @Column(name = "remarks")
    @JsonProperty("Remarks")
    private String Remarks;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFunctional() {
        return Functional;
    }

    public void setFunctional(String functional) {
        Functional = functional;
    }

    public String getBuilding() {
        return Building;
    }

    public void setBuilding(String building) {
        Building = building;
    }

    public Integer getNo_of_faculty() {
        return No_of_faculty;
    }

    public void setNo_of_faculty(Integer no_of_faculty) {
        No_of_faculty = no_of_faculty;
    }

    public Integer getNo_of_faculty_contractual() {
        return No_of_faculty_contractual;
    }

    public void setNo_of_faculty_contractual(Integer no_of_faculty_contractual) {
        No_of_faculty_contractual = no_of_faculty_contractual;
    }

    public Integer getNo_of_other_staff() {
        return No_of_other_staff;
    }

    public void setNo_of_other_staff(Integer no_of_other_staff) {
        No_of_other_staff = no_of_other_staff;
    }

    public String getHostel_facility() {
        return Hostel_facility;
    }

    public void setHostel_facility(String hostel_facility) {
        Hostel_facility = hostel_facility;
    }

    public Integer getNo_of_seats_in_Hostel() {
        return No_of_seats_in_Hostel;
    }

    public void setNo_of_seats_in_Hostel(Integer no_of_seats_in_Hostel) {
        No_of_seats_in_Hostel = no_of_seats_in_Hostel;
    }

    public Integer getTraining_Halls_No() {
        return Training_Halls_No;
    }

    public void setTraining_Halls_No(Integer training_Halls_No) {
        Training_Halls_No = training_Halls_No;
    }

    public String getTraining_Halls_capacity() {
        return Training_Halls_capacity;
    }

    public void setTraining_Halls_capacity(String training_Halls_capacity) {
        Training_Halls_capacity = training_Halls_capacity;
    }

    public Integer getComputer_Lab_No() {
        return Computer_Lab_No;
    }

    public void setComputer_Lab_No(Integer computer_Lab_No) {
        Computer_Lab_No = computer_Lab_No;
    }

    public String getComputer_Lab_capacity() {
        return Computer_Lab_capacity;
    }

    public void setComputer_Lab_capacity(String computer_Lab_capacity) {
        Computer_Lab_capacity = computer_Lab_capacity;
    }

    public String getDining_Halls_Capacity() {
        return Dining_Halls_Capacity;
    }

    public void setDining_Halls_Capacity(String dining_Halls_Capacity) {
        Dining_Halls_Capacity = dining_Halls_Capacity;
    }

    public Integer getNo_Of_Kitchens() {
        return No_Of_Kitchens;
    }

    public void setNo_Of_Kitchens(Integer no_Of_Kitchens) {
        No_Of_Kitchens = no_Of_Kitchens;
    }

    public Integer getAuditorium_Committee_Room_No() {
        return Auditorium_Committee_Room_No;
    }

    public void setAuditorium_Committee_Room_No(Integer auditorium_Committee_Room_No) {
        Auditorium_Committee_Room_No = auditorium_Committee_Room_No;
    }

    public String getAuditorium_Committee_Room_Capacity() {
        return Auditorium_Committee_Room_Capacity;
    }

    public void setAuditorium_Committee_Room_Capacity(String auditorium_Committee_Room_Capacity) {
        Auditorium_Committee_Room_Capacity = auditorium_Committee_Room_Capacity;
    }

    public String getRemarks() {
        return Remarks;
    }

    public void setRemarks(String remarks) {
        Remarks = remarks;
    }
}
