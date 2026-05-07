package com.insurance.model;

public class HealthPolicy extends Policy {

    public HealthPolicy(int policyId,
                        String customerName,
                        double premium) {

        super(policyId, customerName, premium);
    }

    @Override
    public double calculatePremium() {

        return premium + 2000;
    }
}