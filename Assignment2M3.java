import java.math.BigInteger;
import java.util.Scanner;

// Rational class using BigInteger
class Rational {
    private BigInteger numerator;
    private BigInteger denominator;

    // Default constructor: 0/1
    public Rational() {
        this(BigInteger.ZERO, BigInteger.ONE);
    }

    // Constructor with numerator and denominator
    public Rational(BigInteger numerator, BigInteger denominator) {
        if (denominator.equals(BigInteger.ZERO)) {
            throw new ArithmeticException("Denominator cannot be zero");
        }
        // Normalize sign: denominator always positive
        if (denominator.compareTo(BigInteger.ZERO) < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
        BigInteger gcd = numerator.gcd(denominator); // Reduce fraction
        this.numerator = numerator.divide(gcd);
        this.denominator = denominator.divide(gcd);
    }

    // Addition
    public Rational add(Rational other) {
        BigInteger num = numerator.multiply(other.denominator).add(other.numerator.multiply(denominator));
        BigInteger den = denominator.multiply(other.denominator);
        return new Rational(num, den);
    }

    // Subtraction
    public Rational subtract(Rational other) {
        BigInteger num = numerator.multiply(other.denominator).subtract(other.numerator.multiply(denominator));
        BigInteger den = denominator.multiply(other.denominator);
        return new Rational(num, den);
    }

    // Multiplication
    public Rational multiply(Rational other) {
        BigInteger num = numerator.multiply(other.numerator);
        BigInteger den = denominator.multiply(other.denominator);
        return new Rational(num, den);
    }

    // Division
    public Rational divide(Rational other) {
        if (other.numerator.equals(BigInteger.ZERO)) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        BigInteger num = numerator.multiply(other.denominator);
        BigInteger den = denominator.multiply(other.numerator);
        return new Rational(num, den);
    }

    // toString method
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}

// Test program
public class Exercise13_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter rational r1 with numerator and denominator seperated by a space: ");
        BigInteger n1 = input.nextBigInteger();
        BigInteger d1 = input.nextBigInteger();
        Rational r1 = new Rational(n1, d1);

        System.out.print("Enter rational r2 with numerator and denominator seperated by a space: ");
        BigInteger n2 = input.nextBigInteger();
        BigInteger d2 = input.nextBigInteger();
        Rational r2 = new Rational(n2, d2);

        System.out.println(r1 + " + " + r2 + " = " + r1.add(r2));
        System.out.println(r1 + " - " + r2 + " = " + r1.subtract(r2));
        System.out.println(r1 + " * " + r2 + " = " + r1.multiply(r2));
        System.out.println(r1 + " / " + r2 + " = " + r1.divide(r2));
    }
}
