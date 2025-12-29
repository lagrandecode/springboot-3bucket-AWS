package com.example.studentimages3bucket.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue
    private UUID id;

    @Column
    private String name;

    @Column(length = 500)
    private String imageKey;

    @Column
    private String imageUrl;
}
