package org.example.service;

import org.example.model.Company;
import  org.example.repositry.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    @Autowired
    CompanyRepository companyRepository;
    public void getAllCompanies(){

        List<Company>l=companyRepository.findAll();
        for(Company c:l){
            System.out.println(c.toString());
        }

    }
    public void addCompany(String name){
        Company c=new Company();
        c.setName(name);
        companyRepository.save(c);
    }
}
