package org.example.controller;

import org.example.model.Company;
import org.example.model.Medicine;

import org.example.service.CompanyService;
import org.example.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class controller {

    @Autowired
    CompanyService companyService;
    @Autowired
    MedicineService medicineService;

//    @GetMapping("/companies")
//    public List<Company> getAllCompanies(){
//        return companyService.getAllCompanies();
//    }

//    @GetMapping("/medicines")
//    public  List<Medicine> getAllMedicines(){
//        return medicineService.getAllMediciens();
//    }

//    @PostMapping("/addMedicine")
//    public void addMedicine(Medicine m){
//        medicineService.addMedicine(m);
//    }
//    @PostMapping("/addCompany")
//    public void addMedicine(Company c){
//        companyService.addCompany(c);
//    }


}
