package com.mthree.crud_app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    private Long id;

    private String name;
    private Double fees;

    @Column(name = "subName")
    private String subName;

    public Student() {
    }

    public Student(Long id, String name, Double fees, String subName) {
        this.id = id;
        this.name = name;
        this.fees = fees;
        this.subName = subName;
    }

}
