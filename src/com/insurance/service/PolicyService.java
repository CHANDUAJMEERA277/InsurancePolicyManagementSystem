package com.insurance.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.insurance.database.DBConnection;
import com.insurance.exception.InvalidPremiumException;
import com.insurance.model.HealthPolicy;
import com.insurance.model.VehiclePolicy;
import com.insurance.threads.RenewalThread;

public class PolicyService {

    Connection con;

    Scanner sc = new Scanner(System.in);

    // Add Policy
    public void addPolicy() {

        try {

            con = DBConnection.getConnection();

            System.out.println("Enter Policy ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Customer Name:");
            String name = sc.nextLine();

            // SHOW AVAILABLE POLICIES
            System.out.println("\n===== AVAILABLE POLICIES =====");

            System.out.println("1. Health Policy (+2000)");
            System.out.println("2. Vehicle Policy (+1500)");

            System.out.println("Select Policy Type:");

            int policyChoice = sc.nextInt();

            System.out.println("Enter Base Premium:");

            double premium = sc.nextDouble();

            if(premium <= 0) {

                throw new InvalidPremiumException(
                        "Invalid Premium Amount");
            }

            String type = "";

            double finalPremium = premium;

            // HEALTH POLICY
            if(policyChoice == 1) {

                type = "Health";

                HealthPolicy hp =
                        new HealthPolicy(
                                id,
                                name,
                                premium);

                finalPremium =
                        hp.calculatePremium();
            }

            // VEHICLE POLICY
            else if(policyChoice == 2) {

                type = "Vehicle";

                VehiclePolicy vp =
                        new VehiclePolicy(
                                id,
                                name,
                                premium);

                finalPremium =
                        vp.calculatePremium();
            }

            else {

                System.out.println(
                        "Invalid Policy Type");

                return;
            }

            System.out.println(
                    "Final Calculated Premium = "
                    + finalPremium);

            String query =
                    "INSERT INTO policies VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, type);
            ps.setDouble(4, finalPremium);

            ps.executeUpdate();

            System.out.println(
                    "Policy Added Successfully");
        }

        catch (InvalidPremiumException e) {

            System.out.println(
                    e.getMessage());
        }

        catch (Exception e) {

            System.out.println(e);
        }
    }

    // View Policies
    public void viewPolicies() {

        try {

            con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM policies";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== POLICY RECORDS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("policy_id")
                        + " | "
                        + rs.getString("customer_name")
                        + " | "
                        + rs.getString("policy_type")
                        + " | "
                        + rs.getDouble("premium")
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Delete Policy
    public void deletePolicy() {

        try {

            con = DBConnection.getConnection();

            System.out.println(
                    "Enter Policy ID to Delete:");

            int id = sc.nextInt();

            String query =
                    "DELETE FROM policies WHERE policy_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                        "Policy Deleted Successfully");

            } else {

                System.out.println(
                        "Policy Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Renew Policy
    public void renewPolicy() {

        RenewalThread rt =
                new RenewalThread();

        rt.start();
    }
}