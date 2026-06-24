package com.bcd.demo.HospitalApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcd.demo.HospitalApp.entity.HospitalEntity;
import com.bcd.demo.HospitalApp.repository.HospitalRepository;

@Service
public class HospitalService {

    @Autowired
    HospitalRepository hospitalRepo;

    public String createHospital(HospitalEntity hospitalDetails)
    {
        hospitalRepo.save(hospitalDetails);
        return "Hospital details inserted successfully";
    }

    public List<HospitalEntity> readAllHospitals()
    {
        return hospitalRepo.findAll();
    }

    public HospitalEntity readParticularHospital(int hospitalId)
    {
        return hospitalRepo.findById(hospitalId).get();
    }

    public String deleteParticularHospital(int hospitalId)
    {
        hospitalRepo.deleteById(hospitalId);
        return "Hospital deleted successfully";
    }
}