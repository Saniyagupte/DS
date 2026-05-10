//Final correct one

import CalcModule.*;

class CalculatorImpl extends CalculatorPOA {

    public double add(double a, double b) { return a + b; }
    public double sub(double a, double b) { return a - b; }
    public double mul(double a, double b) { return a * b; }

    public double div(double a, double b) {
        return (b == 0) ? 0 : a / b;
    }
}

