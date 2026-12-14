package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void additionDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.add(5, 3);

        assertEquals(8, resultat);
    }
    @Test
    void soustraireDeuxEntiers(){
        Calculator calculator=new Calculator();
        int res=calculator.subtract(3,5);
        assertEquals(-2,res);
    }
    @Test
    void multiplyDeuxEntiers(){
        Calculator calculator=new Calculator();
        int res=calculator.multiply(6,4);
        assertEquals(24,res);
    }
    @Test
    void divideDeuxEntiers(){
        Calculator calculator=new Calculator();
        double res =calculator.divide(7,2);
        assertEquals(3.5,res,1e-9);
    }
    @Test
    void calculateTotal(){
        Calculator calculator=new Calculator();
        double res=calculator.calculateTotal(120,3);
        assertEquals(360,res,1e-9);
    }
    @Test
    void applyDiscount(){
        Calculator calculator=new Calculator();
        double res=calculator.applyDiscount(500,10);
        assertEquals(450,res,1e-9);
    }


    @Test
    void multiplyParZero(){
        Calculator calculator=new Calculator();
        int res=calculator.multiply(8,0);
        assertEquals(0,res);
    }
    @Test
    void divideZeroParCinq(){
        Calculator calculator=new Calculator();
        double res=calculator.divide(0,5);
        assertEquals(0,res,1e-9);
    }
    @Test
    void calculateTotalPrixZero(){
        Calculator calculator=new Calculator();
        double res=calculator.calculateTotal(0,2);
        assertEquals(0,res,1e-9);
    }
    @Test
    void applyDiscountTauxZero(){
        Calculator calculator=new Calculator();
        double res=calculator.applyDiscount(500,0);
        assertEquals(500,res,1e-9);
    }
    @Test
    void applyDiscountTauxCent(){
        Calculator calculator=new Calculator();
        double res=calculator.applyDiscount(500,100);
        assertEquals(0,res,1e-9);
    }


    @Test
    void divideParZeroLeveException(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class,()->calculator.divide(5,0));
    }
    @Test
    void calculateTotalPrixNegatifLeveException(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class,()->calculator.calculateTotal(-10,2));
    }
    @Test
    void calculateTotalQuantiteZeroLeveException(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class,()->calculator.calculateTotal(10,0));
    }
    @Test
    void applyDiscountMontantNegatifLeveException(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class,()->calculator.applyDiscount(-100,10));
    }
    @Test
    void applyDiscountTauxNegatifLeveException(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class,()->calculator.applyDiscount(100,-1));
    }
    @Test
    void applyDiscountTauxSuperieurCentLeveException(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class,()->calculator.applyDiscount(100,101));
    }
}
