package com.example.emi.controller;
import com.example.emi.dto.EmiDto;
import com.example.emi.dto.EmiResponse;
import com.example.emi.service.EmiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/emi")
@CrossOrigin("*")
public class EmiController {

    @Autowired
    private EmiService emiservice;

    @PostMapping("/calculate")

    public ResponseEntity<EmiResponse> calculateEmi(@RequestBody EmiDto emi){
        return new ResponseEntity<>(emiservice.emiCalculator(emi), HttpStatus.OK);
    }
}
