package com.placementadda.day01;

public class BatchSchedulePrinter {
    public static void main(String[] args) {
                System.out.println("=====================================================================");
                System.out.println(" PLACEMENT ADDA SPRINT 1 DAILY 4-HOUR TRAINING TIMETABLE (JDK 21)");
                System.out.println("======================================================================");

                System.out.printf("%-6s | %-24s | %-22s | %-8s%n",
                        "DAY", "SESSION (2 HRS)", "LIVE GUIDED LAB (2 HRS)", "TICKET");

                System.out.println("----------------------------------------------------------------------");

                System.out.printf("%-6s  %-24s  %-22s  %-8s%n", "Mon", "Java Basics", "Java Practice", "T-01");

                System.out.printf("%-6s  %-24s  %-22s  %-8s%n", "Tue", "Variables", "Variables Practice", "T-02");

                System.out.printf("%-6s  %-24s  %-22s  %-8s%n", "Wed", "Data Types", "Data Types Practice", "T-03");

                System.out.printf("%-6s  %-24s  %-22s  %-8s%n", "Thu", "Operators", "Operator Practice", "T-04");

                System.out.printf("%-6s  %-24s  %-22s  %-8s%n", "Fri", "Conditional Statements", "If-Else Practice", "T-05");

                System.out.printf("%-6s  %-24s  %-22s  %-8s%n", "Sat", "Loops", "Loop Practice", "T-06");

                System.out.println("-------------------------------------------------------");

                System.out.println("TOTAL DAYS: 6");
                System.out.println("DAILY TRAINING 4 HOURS (2 HOURS SESSION and 2 HOURS LAB)");

                System.out.println("================================================================");

            }
        }
