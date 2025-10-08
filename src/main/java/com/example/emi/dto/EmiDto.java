package com.example.emi.dto;

public class EmiDto {
    private double principal;
    private double rate;
    private int time;

    public EmiDto(double principal, double rate, int time){
        this.principal=principal;
        this.rate = rate;
        this.time = time;
    }
    public double getPrincipal(){return principal;}
    public void setPrincipal(double principal) {this.principal = principal;}
    public double getRate(){return rate;}
    public void setRate(double rate){this.rate = rate;}
    public int getTime(){return time;}
    public void setTime(int time){this.time =time;}
}
