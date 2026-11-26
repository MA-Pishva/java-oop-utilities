public class Rational {
    private int denominator = 0;
    private int numerator = 0;

    public Rational() {
        int numerator = 2;
        int denominator = 4;
        this.denominator = denominator;
        this.numerator = numerator;
    }

    public Rational(int numerator, int denominator) {
        this.denominator = denominator;
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public Rational simplifiedDeduction(Rational rational) {
        rational.numerator = this.numerator;
        rational.denominator = this.denominator;

        int denominator1 = this.denominator;
        int numerator1 = this.numerator;

        if (denominator1 >= numerator1) {
            for (int index = denominator1; index > 1; index--) {
                if (numerator1 % index == 0 && denominator1 % index == 0) {
                    rational.numerator = numerator1 / index;
                    rational.denominator = denominator1 / index;

                    denominator1 = rational.denominator;
                    numerator1 = rational.numerator;
                }
            }
        } else {
            for (int index = numerator1; index > 0; index--) {
                if (denominator1 % index == 0 && numerator1 % index == 0) {
                    rational.denominator = denominator1 / index;
                    rational.numerator = numerator1 / index;

                    denominator1 = rational.denominator;
                    numerator1 = rational.numerator;
                }
            }
        }

        return rational;
    }

    public Rational add(Rational rational) {
        Rational rational1 = new Rational();

        System.out.print("The result of the phrase {" + this.numerator + "/" + this.denominator + "+" + rational.numerator + "/" + rational.denominator + "} is ");

        rational1.denominator = this.denominator * rational.denominator;
        rational1.numerator = (this.numerator * rational.denominator) + (rational.numerator * this.denominator);

        System.out.println(rational1.numerator + "/" + rational1.denominator);

        return rational1;
    }

    public Rational sub(Rational rational) {
        Rational rational1 = new Rational();

        System.out.print("The result of the phrase {" + this.numerator + "/" + this.denominator + "-" + rational.numerator + "/" + rational.denominator + "} is ");

        rational1.denominator = this.denominator * rational.denominator;
        rational1.numerator = (this.numerator * rational.denominator) - (rational.numerator * this.denominator);

        System.out.println(rational1.numerator + "/" + rational1.denominator);

        return rational1;
    }

    public Rational mul(Rational rational) {
        System.out.print("The result of the phrase {" + this.numerator + "/" + this.denominator + "*" + rational.numerator + "/" + rational.denominator + "} is ");

        Rational rational1 = new Rational();

        rational1.denominator = this.denominator * rational.denominator;
        rational1.numerator = rational.numerator * numerator;

        System.out.println(rational1.numerator + "/" + rational1.denominator);

        return rational1;
    }

    public Rational div(Rational rational) {
        System.out.print("The result of the phrase {" + this.numerator + "/" + this.denominator + ":" + rational.numerator + "/" + rational.denominator + "} is ");

        Rational rational1 = new Rational();

        rational1.denominator = this.denominator * rational.numerator;
        rational1.numerator = this.numerator * rational.denominator;

        System.out.println(rational1.numerator + "/" + rational1.denominator);

        return rational1;
    }

    public Rational reverse() {
        Rational rational1 = new Rational();

        rational1.denominator = this.numerator;
        rational1.numerator = this.denominator;

        System.out.println("The reverse of {" + this.numerator + "/" + this.denominator + "} is " + rational1.numerator + "/" + rational1.denominator);

        return rational1;
    }

    public static Rational convert(String str) {
        Rational rational = new Rational();
        Rational rational1 = new Rational();
        Rational rational2 = new Rational();

        String basicPhrase = str;
        String str1 = new String();
        String str2 = new String();
        String str3 = new String();
        String str4 = new String();

        int number1 = 0, number2 = 0;

        for (int index = 1; str.length() > index; index++) {
            if (str.charAt(index) == '*' || str.charAt(index) == ':') {
                if (str.charAt(index) == '*') {
                    int i = index - 1;
                    while (str.charAt(i) != '/') {
                        str1 = str.charAt(i) + str1;
                        i--;
                    }
                    i--;
                    while ((int) str.charAt(i) <= 57 && (int) str.charAt(i) >= 48) {
                        str2 = str.charAt(i) + str2;
                        number1 = i;
                        i--;
                        if (i < 0) {
                            number1 = i + 1;
                            break;
                        }
                    }
                    if (i == 0) {
                        if (str.charAt(i) == '-') {
                            str2 = str.charAt(i) + str2;
                            number1--;
                        }
                    }
                    i = index + 1;
                    while (str.charAt(i) != '/') {
                        str3 = str3 + str.charAt(i);
                        i++;
                    }
                    i++;
                    while (str.charAt(i) <= 57 && str.charAt(i) >= 48) {
                        str4 = str4 + str.charAt(i);
                        number2 = i + 1;
                        i++;
                        if (i >= str.length()) {
                            number2 = i;
                            break;
                        }
                    }

                    rational1.denominator = Integer.parseInt(str1);
                    rational1.numerator = Integer.parseInt(str2);
                    rational2.numerator = Integer.parseInt(str3);
                    rational2.denominator = Integer.parseInt(str4);

                    rational = rational1.mul(rational2);

                    str1 = String.valueOf(rational.numerator);
                    str2 = String.valueOf(rational.denominator);

                    str3 = str1 + "/" + str2;
                    str4 = str.substring(number1, number2);

                    str = str.replace(str4, str3);

                    str1 = "";
                    str2 = "";
                    str3 = "";
                    str4 = "";

                    index = 1;
                }

                if (str.charAt(index) == ':') {
                    int i = index - 1;
                    while (str.charAt(i) != '/') {
                        str1 = str.charAt(i) + str1;
                        i--;
                    }
                    i--;
                    while ((int) str.charAt(i) <= 57 && (int) str.charAt(i) >= 48) {
                        str2 = str.charAt(i) + str2;
                        number1 = i;
                        i--;
                        if (i < 0) {
                            number1 = i + 1;
                            break;
                        }
                    }
                    if (i == 0) {
                        if (str.charAt(i) == '-') {
                            str2 = str.charAt(i) + str2;
                            number1--;
                        }
                    }
                    i = index + 1;
                    while (str.charAt(i) != '/') {
                        str3 = str3 + str.charAt(i);
                        i++;
                    }
                    i++;
                    while (str.charAt(i) <= 57 && str.charAt(i) >= 48) {
                        str4 = str4 + str.charAt(i);
                        number2 = i + 1;
                        i++;
                        if (i >= str.length()) {
                            number2 = i;
                            break;
                        }
                    }

                    rational1.denominator = Integer.parseInt(str1);
                    rational1.numerator = Integer.parseInt(str2);
                    rational2.numerator = Integer.parseInt(str3);
                    rational2.denominator = Integer.parseInt(str4);

                    rational = rational1.div(rational2);

                    str1 = String.valueOf(rational.numerator);
                    str2 = String.valueOf(rational.denominator);

                    str3 = str1 + "/" + str2;
                    str4 = str.substring(number1, number2);

                    str = str.replace(str4, str3);

                    str1 = "";
                    str2 = "";
                    str3 = "";
                    str4 = "";

                    index = 1;
                }
            }
        }

        for (int index = 1; str.length() > index; index++) {
            if (str.charAt(index) == '+' || str.charAt(index) == '-') {
                if (str.charAt(index) == '+') {
                    int i = index - 1;
                    while (str.charAt(i) != '/') {
                        str1 = str.charAt(i) + str1;
                        i--;
                    }
                    i--;
                    while ((int) str.charAt(i) <= 57 && (int) str.charAt(i) >= 48) {
                        str2 = str.charAt(i) + str2;
                        number1 = i;
                        i--;
                        if (i < 0) {
                            number1 = i + 1;
                            break;
                        }
                    }
                    if (i == 0) {
                        if (str.charAt(i) == '-') {
                            str2 = str.charAt(i) + str2;
                            number1--;
                        }
                    }
                    i = index + 1;
                    while (str.charAt(i) != '/') {
                        str3 = str3 + str.charAt(i);
                        i++;
                    }
                    i++;
                    while (str.charAt(i) <= 57 && str.charAt(i) >= 48) {
                        str4 = str4 + str.charAt(i);
                        number2 = i + 1;
                        i++;
                        if (i >= str.length()) {
                            number2 = i;
                            break;
                        }
                    }

                    rational1.denominator = Integer.parseInt(str1);
                    rational1.numerator = Integer.parseInt(str2);
                    rational2.numerator = Integer.parseInt(str3);
                    rational2.denominator = Integer.parseInt(str4);

                    rational = rational1.add(rational2);

                    str1 = String.valueOf(rational.numerator);
                    str2 = String.valueOf(rational.denominator);

                    str3 = str1 + "/" + str2;
                    str4 = str.substring(number1, number2);

                    str = str.replace(str4, str3);

                    str1 = "";
                    str2 = "";
                    str3 = "";
                    str4 = "";

                    index = 1;
                }

                if (str.charAt(index) == '-') {
                    int i = index - 1;
                    while (str.charAt(i) != '/') {
                        str1 = str.charAt(i) + str1;
                        i--;
                    }
                    i--;
                    while ((int) str.charAt(i) <= 57 && (int) str.charAt(i) >= 48) {
                        str2 = str.charAt(i) + str2;
                        number1 = i;
                        i--;
                        if (i < 0) {
                            number1 = i + 1;
                            break;
                        }
                    }
                    if (i == 0) {
                        if (str.charAt(i) == '-') {
                            str2 = str.charAt(i) + str2;
                            number1--;
                        }
                    }
                    i = index + 1;
                    while (str.charAt(i) != '/') {
                        str3 = str3 + str.charAt(i);
                        i++;
                    }
                    i++;
                    while (str.charAt(i) <= 57 && str.charAt(i) >= 48) {
                        str4 = str4 + str.charAt(i);
                        number2 = i + 1;
                        i++;
                        if (i >= str.length()) {
                            number2 = i;
                            break;
                        }
                    }

                    rational1.denominator = Integer.parseInt(str1);
                    rational1.numerator = Integer.parseInt(str2);
                    rational2.numerator = Integer.parseInt(str3);
                    rational2.denominator = Integer.parseInt(str4);

                    rational = rational1.sub(rational2);

                    str1 = String.valueOf(rational.numerator);
                    str2 = String.valueOf(rational.denominator);

                    str3 = str1 + "/" + str2;
                    str4 = str.substring(number1, number2);

                    str = str.replace(str4, str3);

                    str1 = "";
                    str2 = "";
                    str3 = "";
                    str4 = "";

                    index = 1;
                }
            }
        }

        System.out.println("The result of the phrase {" + basicPhrase + "} is " + rational.numerator + "/" + rational.denominator);

        return rational;
    }

    public static Rational convertP(String str) {
        Rational rational = new Rational();

        int number1 = 0;

        String str1 = new String();
        String str2 = new String();
        String str3 = new String();
        String str4 = new String();

        for (int index = 0; index < str.length(); index++) {
            if (str.charAt(index) == '(') {
                number1++;
            }
        }

        for (int index = 0; index < str.length(); index++) {
            if (number1 != 0 && str.charAt(index) == '(') {
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) == ')') {
                        str1 = str.substring(index + 1, i);

                        rational = rational.convert(str1);

                        str2 = String.valueOf(rational.numerator);
                        str3 = String.valueOf(rational.denominator);

                        str4 = str2 + "/" + str3;
                        str1 = str.substring(index, i + 1);

                        str = str.replace(str1, str4);

                        index = 0;
                        number1--;

                        break;
                    }
                }
            }
        }

        if (number1 == 0) {
            rational = rational.convert(str);
        }

        return rational;
    }

    public void print() {
        Rational rational = new Rational(this.numerator, this.denominator);
        rational = simplifiedDeduction(rational);

        System.out.println("The Simplified of " + this.numerator + "/" + this.denominator + " is : " + rational.numerator + "/" + rational.denominator);
    }
}
