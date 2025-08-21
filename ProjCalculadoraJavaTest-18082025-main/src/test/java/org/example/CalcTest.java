package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class testeUnitarios {

    @Test
    void E1() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("2");
        calc.handleOp("+");
        calc.handleNumber("3");
        calc.handleEq();
        assertEquals("5.0", calc.getDisplayValue());
    }

    @Test
    void E2() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("9");
        calc.handleOp("-");
        calc.handleNumber("4");
        calc.handleEq();
        assertEquals("5.0", calc.getDisplayValue());
    }

    @Test
    void E3() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("7");
        calc.handleOp("*");
        calc.handleNumber("8");
        calc.handleEq();
        assertEquals("56.0", calc.getDisplayValue());
    }

    @Test
    void E4() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("8");
        calc.handleOp("/");
        calc.handleNumber("2");
        calc.handleEq();
        assertEquals("4.0", calc.getDisplayValue());
    }

    @Test
    void E5() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("1");
        calc.handleDot();
        calc.handleNumber("5");
        calc.handleOp("+");
        calc.handleNumber("2");
        calc.handleEq();
        assertEquals("3.5", calc.getDisplayValue());
    }

    @Test
    void E6() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("1");
        calc.handleNumber("2");
        calc.handleNumber("3");
        calc.handleClearEntry();
        calc.handleNumber("4");
        calc.handleEq();
        assertEquals("4.0", calc.getDisplayValue());
    }

    @Test
    void B1() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("2");
        calc.handleOp("+");
        calc.handleNumber("3");
        calc.handleOp("*");
        calc.handleNumber("4");
        calc.handleEq();
        assertEquals("20.0", calc.getDisplayValue());
    }

    @Test
    void B2() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("3");
        calc.handleDot();
        calc.handleDot();
        calc.handleNumber("1");
        assertTrue(calc.getDisplayValue().contains(".."));
    }

    @Test
    void B3() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("2");
        calc.handleNumber("0");
        calc.handleNumber("0");
        calc.handleOp("+");
        calc.handleNumber("1");
        calc.handleNumber("0");
        calc.handlePercent();
        calc.handleEq();
        assertEquals("200.1", calc.getDisplayValue());
    }

    @Test
    void B4() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("5");
        calc.handleOp("+");
        calc.handleNumber("3");
        calc.handleNeg();
        assertTrue(calc.getDisplayValue().startsWith("-"));
    }

    @Test
    void B5() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("5");
        calc.handleOp("/");
        calc.handleNumber("0");
        calc.handleEq();
        assertEquals("Infinity", calc.getDisplayValue());
    }

    @Test
    void B6() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("2");
        calc.handleOp("+");
        calc.handleNumber("3");
        calc.handleEq();
        calc.handleEq();
        assertEquals("5.0", calc.getDisplayValue());
    }

    @Test
    void B7() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("2");
        calc.handleOp("+");
        calc.handleNumber("2");
        assertEquals("2", calc.getDisplayValue());
    }

    @Test
    void B8() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("9");
        calc.handleOp("+");
        calc.handleNumber("1");
        calc.handleClearAll();
        calc.handleNumber("7");
        calc.handleEq();
        assertEquals("7.0", calc.getDisplayValue());
    }

    @Test
    void B9() {
        CalculatorBuggy calc = new CalculatorBuggy();
        calc.handleNumber("0");
        calc.handleDot();
        calc.handleNumber("1");
        calc.handleOp("+");
        calc.handleNumber("0");
        calc.handleDot();
        calc.handleNumber("2");
        calc.handleEq();
        assertEquals("0.30000000000000004", calc.getDisplayValue());
    }
}
