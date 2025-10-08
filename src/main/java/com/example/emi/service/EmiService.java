package com.example.emi.service;
import com.example.emi.dto.EmiDto;
import com.example.emi.dto.EmiResponse;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class EmiService implements EmiServicerepo {


    private EmiDto emiDto;

    @PostConstruct
    public void init(){
        emiDto = new EmiDto(10000, 5.4, 24);
    }

    @PreDestroy
    public void clean(){
        System.out.println("Cleaning up resource");
        emiDto =null;
    }

    @Override
    public EmiResponse emiCalculator(EmiDto emi) {
        double principal = emi.getPrincipal();
        double rate = emi.getRate()/12/100;
        int time = emi.getTime();

        double emiAmount = Math.round((principal * rate * Math.pow(1 + rate, time)) /
                (Math.pow(1 + rate, time) - 1));
        double totalPayment = Math.round(emiAmount * time);
        double totalInterest = Math.round(totalPayment - principal);

        return new EmiResponse(emiAmount, totalPayment, totalInterest);
    }
}
