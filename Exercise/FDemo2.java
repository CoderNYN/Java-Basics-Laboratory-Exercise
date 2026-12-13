import java.lang.Math;

class FD {
    double principle, interest, years;
    double amount;
    int n = 1;

    FD(){
        principle = 1000;
        interest = 5;
        years = 3;
    }

    FD(double p, double i, double t){
        principle = p;
        interest = i;
        years = t;
    }

    double maturity(){
        // n = 1
        double value = (1 + interest/(100 * n));
        amount = principle * Math.pow(value, n * years);
        return amount;
    }

    void display(){
        System.out.println("Principle: " + principle);
        System.out.println("Rate: " + interest);
        System.out.println("Period: " + years);
        System.out.println();
    }
}

class FDemo2 {
    public static void main(){
        FD fd1 = new FD(); // no-argument constructor
        FD fd2 = new FD(10000, 10, 3); // parameterized constructor
        fd1.display();
        fd2.display();
    }
}