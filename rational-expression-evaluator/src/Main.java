public class Main {

    public static void main(String[] args) {

        Rational x = new Rational();

        x.print();

        x.setNumerator(2);
        x.setDenominator(5);

        Rational y = new Rational(246, 150);
        Rational z = new Rational();

        y.print();

        z = x.add(y);
        z.print();

        z = x.sub(y);
        z.print();

        z = x.mul(y);
        z.print();

        z = x.div(y);
        z.print();

        z = x.reverse();
        z.print();

        z = Rational.convert("5/3*3/5:1/2+1/2");
        z.print();

        z = Rational.convertP("5/3*3/5:(1/2+1/2)");
        z.print();

        z = x.add(Rational.convertP("(5/3*3/5):(6/4-1/2)"));
        z.print();

        z = x.mul(y.add(Rational.convertP("3/2*(5/3:2/4)*(5/2+11/6)")));
        z.print();
    }
}
