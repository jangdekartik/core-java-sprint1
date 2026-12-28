package com.placementadda.day01;

public class FeeReceiptFormatter {
    public static void main(String[] args) {
        System.out.println("Placement ADDA fee receipt showing Course Name");
                String courseName = "java full stack";
                int baseFee = 100_000;
                double discountPercent = 7.0;
                double gstPercent = 18.0;
                // Calculate Discount
                double discount = (double) baseFee * discountPercent / 100;
                // Calculate Fee After Discount
                double afterDiscount = baseFee - discount;
                // Calculate 18% GST
                double gst = afterDiscount * gstPercent / 100;
                // Calculate Total Payable
                double totalPayable = afterDiscount + gst;
                System.out.println("==========================================");
                System.out.println("          PLACEMENT ADDA");
                System.out.println("             FEE RECEIPT");
                System.out.println("==========================================");
                System.out.printf("%-22s : %s%n", "Course Name", courseName);
                System.out.printf("%-22s : ₹%,10.2f%n", "Base Fee", (double) baseFee);
                System.out.printf("%-22s : ₹%,10.2f%n", "Discount (10%)", discount);
                System.out.printf("%-22s : ₹%,10.2f%n", "Fee After Discount", afterDiscount);
                System.out.printf("%-22s : ₹%,10.2f%n", "GST (18%)", gst);
                System.out.println("------------------------------------------");
                System.out.printf("%-22s : ₹%,10.2f%n", "Total Payable", totalPayable);
                System.out.println("==========================================");
//                double drift = 0.1 + 0.2;
//                System.out.println("Double Drift (0.1 + 0.2): " + drift);
            }
        }
