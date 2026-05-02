package org.example.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Setter
@Table(name = "companies")
public class Company {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
   private int id;
    private  String name;

}
