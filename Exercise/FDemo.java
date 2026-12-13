import java.lang.Math;

class FD {
    double principle, interest, years;
    double amount;
    int n = 1;

    double maturity(){
        // n = 1
        double value = (1 + interest/(100 * n));
        amount = principle * Math.pow(value, n * years);
        return amount;
    }
}

class FDemo {
    public static void main(){
        FD fd1 = new FD();
        FD fd2 = new FD();

        fd1.principle = 10000;
        fd1.interest = 10;
        fd1.years = 3;

        fd2.principle = 20000;
        fd2.interest = 10;
        fd2.years = 3;

        double amt1 = fd1.maturity();
        double amt2 = fd2.maturity(); 
        System.out.println("Amount1: " + amt1);
        System.out.println("Amount2: " + amt2);
    }
}