package com.example.emi.service;

import com.example.emi.dto.EmiDto;
import com.example.emi.dto.EmiResponse;

@FunctionalInterface
public interface EmiServicerepo {

    public EmiResponse emiCalculator(EmiDto emi);

}
