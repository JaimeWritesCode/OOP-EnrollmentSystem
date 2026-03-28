package service;

import org.example.service.TuitionFeePayment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*; //Test with covers checks the percentage of the code working

class TuitionFeePaymentTest {
    private TuitionFeePayment tuitionFeePayment;

    @BeforeEach
    void setup(){
        tuitionFeePayment = new TuitionFeePayment();
    }

    @Test //majority of the functions should be tested
    @DisplayName("Calculation of Tuition Fee")
    void shouldReturnCalculationOfTheTuitionFeePayment(){
        assertEquals(2700, tuitionFeePayment);
    }

    @Test
    void shouldMakePayment(){
        tuitionFeePayment.calculateTuitionFee(3, 10);

        //Act
        tuitionFeePayment.makePayment(1000); //1000

        //Assert
        assertEquals(1700, tuitionFeePayment.getRemainingBalance());
    }

    @Test
    void shouldCheckIfTheTuitionFeeIsNotFullyPaid(){
        tuitionFeePayment.calculateTuitionFee(3, 0.10); //1000

        //Act
        tuitionFeePayment.makePayment(1000);

        assertFalse(tuitionFeePayment.isFullyPaid());
    }

    @Test
    void shouldCheckIfTheTuitionFeeIsFullyPaid(){
        tuitionFeePayment.calculateTuitionFee(3, 0.10); //2700

        //Act
        tuitionFeePayment.makePayment(1000);

        assertTrue(tuitionFeePayment.isFullyPaid());
    }

    //clicking breakpoints or the numbers on the left ensures that your code will stop at a specific point

}