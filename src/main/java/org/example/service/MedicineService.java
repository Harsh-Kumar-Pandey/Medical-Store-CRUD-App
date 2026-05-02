package org.example.service;


import org.example.model.Company;
import org.example.model.Medicine;
import org.example.repositry.CompanyRepository;
import org.example.repositry.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MedicineService {

    @Autowired
    MedicineRepository medicineRepository;

    @Autowired
    CompanyRepository companyRepository;

    public void addMedicine(String name, int price, LocalDate mfgDate, LocalDate expDate, String companyName){
       Medicine m=new Medicine();
       m.setName(name);
       m.setPrice(price);
       m.setMfgDate(mfgDate);
       m.setExpDate(expDate);
       Company c=companyRepository.findByName(companyName);
         if(c==null){
             throw new RuntimeException("Company not found: " + companyName);
         }
       m.setCompany(c);

        medicineRepository.save(m);
        System.out.println("Medicine added successfully: " + m.toString());
    }

    public void getAllMediciens(){

        List<Medicine>l=medicineRepository.findAll();
        for(Medicine m:l){
            System.out.println(m.toString());
        }
    }

     public void addBulkMedicine(List<Medicine>m,String companyName){

         Company company = companyRepository.findByName(companyName);

         if (company == null) {
             throw new RuntimeException("Company not found: " + companyName);
         }

            for(Medicine medicine : m){
                medicine.setCompany(company);
                medicineRepository.save(medicine);
                System.out.println("Medicine added successfully: " + medicine.toString());
            }

    }

    public void getMedicinesByName(String name){
        List<Medicine>l=medicineRepository.findMedicinesByName(name);

        for(Medicine m:l){
            System.out.println(m.toString());
        }
    }

    public void  getExpiredMedicines(){
        List<Medicine>l=medicineRepository.findAll();
        for(Medicine m:l){
            if(m.getExpDate().isBefore(LocalDate.now())){
                System.out.println(m.toString());
            }
        }
    }

     public void getMedicinesByCompany(String name){
        List<Medicine>l=medicineRepository.findMedicinesByCompany(name);
        for(Medicine m:l){
            System.out.println(m.toString());
        }
    }

    public void addMultipleMedicines(List<Medicine> medicines,Company company){
        for(Medicine m:medicines){
            m.setCompany(company);
            System.out.println("Medicine added successfully: " + m.toString());
        }
        medicineRepository.saveAll(medicines);
    }

    public void getMedicinesManufacturedBetween(LocalDate start, LocalDate end){
        List<Medicine>l=medicineRepository.findAll();
        for(Medicine m:l){
            if(m.getMfgDate().isAfter(start) && m.getMfgDate().isBefore(end)){
                System.out.println(m.toString());
            }
        }
    }

    public void updateMedicinePrice(int id,int newPrice){
        medicineRepository.updateMedicinePrice(id,newPrice);
        System.out.println("Medicine price updated successfully for ID: " + id);
    }

        public void deleteExpMedicinesByCompanyId(int companyId, LocalDate expDate){
             List<Medicine>l=medicineRepository.findAll();

             for(Medicine m:l){
                 if(m.getCompany().getId()==companyId&&m.getExpDate().isBefore(expDate)){
                     medicineRepository.delete(m);
                     System.out.println("Expired medicine deleted successfully: " + m.toString());
                 }
             }
        }

        public void deleteExpMedicinesByCompanyName(String name, LocalDate expDate){
            List<Medicine>l=medicineRepository.findMedicinesByCompany(name);
            for(Medicine m:l){
                if(m.getExpDate().isBefore(expDate)){
                    medicineRepository.delete(m);
                    System.out.println("Expired medicine deleted successfully: " + m.toString());
                }
            }
        }
}
