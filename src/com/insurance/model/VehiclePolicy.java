package com.insurance.model;

public class VehiclePolicy extends Policy {

    public VehiclePolicy(int policyId,
                         String customerName,
                         double premium) {

        super(policyId, customerName, premium);
    }

    @Override
    public double calculatePremium() {

        return premium + 1500;
    }
}