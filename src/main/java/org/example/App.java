package org.example;

import org.example.model.Company;
import org.example.model.Medicine;
import org.example.service.CompanyService;
import org.example.service.MedicineService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.time.LocalDate;
import java.util.List;


@SpringBootApplication
public class App 
{
    public static void main( String[] args )
    {
        ConfigurableApplicationContext context = SpringApplication.run(App.class, args);
        CompanyService companyService = context.getBean(CompanyService.class);
        MedicineService medicineService = context.getBean(MedicineService.class);

//    companyService.addCompany("PharmaCorp");
//    companyService.addCompany("HealthMed");
//    companyService.addCompany("MedLife");
//    medicineService.addMedicine("PainRelief", 10, LocalDate.of(2023, 1, 1), LocalDate.of(2025, 1, 1), "PharmaCorp");
//    medicineService.addMedicine("CoughSyrup", 15, LocalDate.of(2023, 2, 1), LocalDate.of(2025, 2, 1), "HealthMed");
//    medicineService.addMedicine("VitaminC", 20, LocalDate.of(2023, 3, 1), LocalDate.of(2025, 3, 1), "MedLife");

        // medicineService.getAllMediciens();  // to get all medicines
        // companyService.getAllCompanies();    // to get all companies
      //  medicineService.getExpiredMedicines();  // to get expired medicines
      //  medicineService.getMedicinesManufacturedBetween(LocalDate.of(2020, 1, 1), LocalDate.of(2024,12,30)); // to get medicines manufactured between two dates
      //  medicineService.deleteExpMedicinesByCompanyId(1, LocalDate.now()); // to delete expired medicines by company id
    }
}
