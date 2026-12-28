package com.placementadda.day02;
import java.math.BigDecimal;
import java.math.RoundingMode;
    public class TaxSlabCalculator {
        enum TaxRegime {
            NEW, OLD
        }
        private static final BigDecimal SEVEN_LAKH = new BigDecimal("700000");
        private static final BigDecimal TEN_LAKH = new BigDecimal("1000000");
        private static final BigDecimal FIVE_LAKH = new BigDecimal("500000");
        private static final BigDecimal CESS_FACTOR = new BigDecimal("1.04");
        public static BigDecimal calculateTax(
                TaxRegime regime, BigDecimal annualIncome) {
            // Guard Clauses
            if (regime == null || annualIncome == null || annualIncome.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Regime and non-negative income required");
            }

            // Switch Expression

            BigDecimal tax = switch (regime) {
                case NEW -> {
                    if (annualIncome.compareTo(SEVEN_LAKH) <= 0) {
                        yield BigDecimal.ZERO;
                    } else if (annualIncome.compareTo(TEN_LAKH) <= 0) {
                        BigDecimal taxable = annualIncome.subtract(SEVEN_LAKH);
                        yield taxable.multiply(new BigDecimal("0.10"));
                    } else {
                        BigDecimal firstSlab = new BigDecimal("300000").multiply(new BigDecimal("0.10"));
                        BigDecimal remaining = annualIncome.subtract(TEN_LAKH);
                        BigDecimal secondSlab = remaining.multiply(new BigDecimal("0.15"));
                        yield firstSlab.add(secondSlab);
                    }
                }
                case OLD -> {
                    if (annualIncome.compareTo(FIVE_LAKH) <= 0) {
                        yield BigDecimal.ZERO;
                    }
                    BigDecimal taxable = annualIncome.subtract(FIVE_LAKH);
                    yield taxable.multiply(new BigDecimal("0.20"));
                }
            };
            // Add 4% Cess
            BigDecimal finalTax = tax.multiply(CESS_FACTOR);
            return finalTax.setScale(2, RoundingMode.HALF_EVEN);
        }
        public static void main(String[] args) {
            BigDecimal income = new BigDecimal("8500000");
            BigDecimal result = calculateTax(TaxRegime.NEW, income);
            System.out.println("Annual Income: " + income);
            System.out.println("Final Tax: " + result);
        }
    }