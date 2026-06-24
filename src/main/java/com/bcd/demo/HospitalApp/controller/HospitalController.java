package com.bcd.demo.HospitalApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bcd.demo.HospitalApp.entity.HospitalEntity;
import com.bcd.demo.HospitalApp.service.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    HospitalService hospitalService;

    @PostMapping("/create")
    public String createHospital(@RequestBody HospitalEntity hospital) {
        return hospitalService.createHospital(hospital);
    }

    @GetMapping("/readall")
    public List<HospitalEntity> getAllHospitals() {
        return hospitalService.readAllHospitals();
    }

    @GetMapping("/read/{hospitalId}")
    public HospitalEntity getHospital(@PathVariable int hospitalId) {
        return hospitalService.readParticularHospital(hospitalId);
    }

    @DeleteMapping("/delete/{hospitalId}")
    public String deleteHospital(@PathVariable int hospitalId) {
        return hospitalService.deleteParticularHospital(hospitalId);
    }
}