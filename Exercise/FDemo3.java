import java.lang.Math;

class FD {
    private double principle, interest, years;
    private double amount;
    private int n = 1;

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
        System.out.println("Interest: " + interest);
        System.out.println("Period: " + years);
        System.out.println("Amount: " + maturity());
        System.out.println();
    }
}

class FDemo3 {
    public static void main(){
        FD fd1 = new FD(10000, 10, 3);
        fd1.display();
    }
}











// visibility 3 types: 
// 1. public
// 2. private
// 3. protected
// 4. package