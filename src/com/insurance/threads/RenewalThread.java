package com.insurance.threads;

public class RenewalThread extends Thread {

    @Override
    public void run() {

        System.out.println("Policy Renewal Processing...");

        try {

            Thread.sleep(3000);

        } catch (Exception e) {

            System.out.println(e);
        }

        System.out.println("Policy Renewed Successfully");
    }
}