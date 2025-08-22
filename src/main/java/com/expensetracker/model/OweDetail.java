package com.expensetracker.model;




public class OweDetail {
    private String debtor;
    private String creditor;
    private Double amount;
    
    // Constructors
    public OweDetail() {}
    
    public OweDetail(String debtor, String creditor, Double amount) {
        this.debtor = debtor;
        this.creditor = creditor;
        this.amount = amount;
    }
    
    // Getters and setters
    public String getDebtor() { return debtor; }
    public void setDebtor(String debtor) { this.debtor = debtor; }
    
    public String getCreditor() { return creditor; }
    public void setCreditor(String creditor) { this.creditor = creditor; }
    
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}