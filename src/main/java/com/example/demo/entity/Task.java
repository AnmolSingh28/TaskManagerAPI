package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;


import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class) //for creation date and all those things
@Table(name="tasks")// table name
@SQLRestriction("is_deleted=false")//soft delete
@SQLDelete(sql="UPDATE tasks SET is_deleted=true WHERE id=?") //delete becomes updated so data soft delete hoga
@Data //lombok getters and setters

public class Task {

    @Id //primary key
    @GeneratedValue(strategy= GenerationType.IDENTITY)//primary key unique id auto bana
    //AUTOMATICALLY CREATES UNIQUE IDS FOR THIS FIELD
    // better version is .SEQUENCE for performance
    // because it allows hibernate to batch the inserts and not apply them one by one
    private Long id;
   // @NotBlank(message="Pls fill this")
    private String title;
   // @Size(message="Pls fill this also", min=10)
    private String description;

    @Size(max=15)
    private String status;

    private boolean isDeleted;//soft delete hamesha ke liye delete nhi hoga record db me hoga user ko dikega nhi

    @Column(updatable = false,nullable = false) // ye field update nhi ho skti and null nhi ho skti

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

}
