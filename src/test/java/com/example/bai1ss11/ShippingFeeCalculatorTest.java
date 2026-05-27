package com.example.bai1ss11;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void calculateFeeWithWeightLessThanOrEqualOneKgAndDistanceLessThanTenKm() {
        double fee = calculator.calculateFee(1, 9);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void calculateFeeWithIntegerWeightGreaterThanOneKgAndDistanceFromTenToUnderFiftyKm() {
        double fee = calculator.calculateFee(3, 20);

        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void calculateFeeWithFractionalWeightOnePointFiveKgAndDistanceGreaterThanFiftyKm() {
        double fee = calculator.calculateFee(1.5, 60);

        assertThat(fee).isEqualTo(300000);
    }

    @Test
    void calculateFeeWithFractionalWeightTwoPointThreeKgAndDistanceGreaterThanFiftyKm() {
        double fee = calculator.calculateFee(2.3, 51);

        assertThat(fee).isEqualTo(274000);
    }

    @Test
    void calculateFeeAtDistanceBoundaryTenKm() {
        double fee = calculator.calculateFee(1, 10);

        assertThat(fee).isEqualTo(100000);
    }

    @Test
    void calculateFeeAtDistanceBoundaryFiftyKm() {
        double fee = calculator.calculateFee(1, 50);

        assertThat(fee).isEqualTo(250000);
    }

    @Test
    void calculateFeeWithInvalidWeightThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void calculateFeeWithInvalidDistanceThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}
