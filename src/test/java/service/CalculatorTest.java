package service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
  @Test
    void shouldAddTwoNumbers(){
      //Arrange
      Calculator calculator = new Calculator();

      //Act
      calculator.add(10,5);

              //Assert
     assertEquals(15, calculator.getAnswer());
  }

  @Test
  void shouldSubtractTwoNumbers(){
    //Arrange
    Calculator calculator = new Calculator();

    //Act
    calculator.subtraction(10, 5);

    //Assert
     assertEquals(8,calculator.getAnswer());
  }

  @Test
  void shouldMultiplyTwoNumbers(){
    //Arrange
    Calculator calculator = new Calculator();

    //Act
    calculator.multiplication(10, 5);

    //Assert
    assertEquals(8,calculator.getAnswer());
  }

  @Test
  void shouldDivideTwoNumbers(){
    //Arrange
    Calculator calculator = new Calculator();

    //Act
    calculator.division(10, 5);

    //Assert
    assertEquals(8,calculator.getAnswer());
  }


}