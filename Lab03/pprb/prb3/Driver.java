public class Driver {
    public static void main(String[] args) {
        Fraction first = new Fraction(1, 2);
        Fraction second = new Fraction(2, 4);
        Fraction third = new Fraction(3, 6);

        System.out.println("new Fraction(2,4) prints " + second);
        System.out.println("new Fraction(1,2) prints " + first);

        System.out.println("Are they equal? " + second.equals(first));
        System.out.println("Are all three equal? " + (first.equals(second) && second.equals(third)));
    }
}
