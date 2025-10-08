package com.example.emi.dto;
public class EmiResponse {

    private double emiAmount;
    private double totalPayment;
    private double totalInterest;

    public EmiResponse(double emiAmount, double totalPayment, double totalInterest){
        this.emiAmount = emiAmount;
        this.totalPayment = totalPayment;
        this.totalInterest = totalInterest;
    }

    public double getEmiAmount(){return emiAmount;}
    public void setEmiAmount(double emiAmount){this.emiAmount=emiAmount;}
    public double getTotalPayment() { return totalPayment; }
    public void setTotalPayment(double totalPayment) { this.totalPayment = totalPayment; }
    public double getTotalInterest() { return totalInterest; }
    public void setTotalInterest(double totalInterest) { this.totalInterest = totalInterest; }
}
