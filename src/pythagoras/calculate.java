/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pythagoras;

/**
 *
 * @author 344_10
 */
public class calculate {

    private double a, b, c;

    public calculate() {
        this.a = 0.0;
        this.b = 0.0;
        this.c = 0.0;
    }

    public double getA() {
        return this.a;
    }

    public double getB() {
        return this.b;
    }

    public double getC() {
        return this.c;
    }

    public void setA(double a) {
        this.a = a;

    }

    public void setB(double b) {
        this.b = b;

    }

    public void calArea() {
        try {
            double x = Math.pow(a, 2) + Math.pow(b, 2);
            this.c = Math.sqrt(x);
        } catch (Exception e) {
            System.out.println("error "+e.getMessage());
        }
    }

}
