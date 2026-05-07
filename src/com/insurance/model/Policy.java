package com.insurance.model;

public abstract class Policy {

    protected int policyId;
    protected String customerName;
    protected double premium;

    public Policy(int policyId,
                  String customerName,
                  double premium) {

        this.policyId = policyId;
        this.customerName = customerName;
        this.premium = premium;
    }

    public abstract double calculatePremium();
}