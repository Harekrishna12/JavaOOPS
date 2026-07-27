import java.util.Objects;

public class Fraction {
    private final int num;
    private final int den;

    public Fraction(int num, int den) {
        if (den == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }

        int gcd = gcd(Math.abs(num), Math.abs(den));

        if (num < 0 && den < 0) {
            num = -num;
            den = -den;
        } else if (den < 0) {
            num = -num;
            den = -den;
        }

        this.num = num / gcd;
        this.den = den / gcd;
    }

    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    @Override
    public String toString() {
        return num + "/" + den;
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || getClass() != otherObject.getClass()) {
            return false;
        }

        Fraction otherFraction = (Fraction) otherObject;
        return num == otherFraction.num && den == otherFraction.den;
    }

    @Override
    public int hashCode() {
        return Objects.hash(num, den);
    }
}
