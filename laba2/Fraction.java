public class Fraction {
    int numerator; 
    int denominator;

    public Fraction(int numerator, int denominator) { 
        this.numerator = numerator; 
        this.denominator = denominator; 
    } 
    public Fraction sum(Fraction other) { 
        int newNum = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new Fraction(newNum, newDen);
    } 
    public Fraction sum(int number) { 
        return this.sum(new Fraction(number, 1));
    }

    public Fraction minus(Fraction other) { 
        int newNum = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator; 
        return new Fraction(newNum, newDen); 
    }

    public Fraction minus(int number) { 
        return this.minus(new Fraction(number, 1));
    }

    public Fraction multiply(Fraction other) { 
        int newNum = this.numerator * other.numerator; 
        int newDen = this.denominator * other.denominator; 
        return new Fraction(newNum, newDen);
    } 

    public Fraction multiply(int number) { 
        return this.multiply(new Fraction(number, 1));
    } 

    public Fraction div(Fraction other) {
        int newNum = this.numerator * other.denominator; 
        int newDen = this.denominator * other.numerator; 
        return new Fraction(newNum, newDen); 
    } 

    public Fraction div(int number) { 
        return this.div(new Fraction(number, 1));
    } 

    public String toString() { 
        return numerator + "/" + denominator;
    } 
} 