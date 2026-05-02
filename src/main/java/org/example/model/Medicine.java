package org.example.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Setter

@Entity
@Table(name="medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    private String name;
    private int price;
    private  LocalDate mfgDate;
    private  LocalDate expDate;

    @ManyToOne
    @JoinColumn(name="company_id")
    private Company company;
}

