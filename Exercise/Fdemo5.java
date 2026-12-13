import java.lang.Math;

class FD {
    // class variable
    private static int totDeposit;

    // instance variable
    private double principle, interest, years;
    private double amount;
    int n = 1;

    FD(double p, double i, double t){
        principle = p;
        interest = i;
        years = t;
        totDeposit = totDeposit + 1;
    }

    // Accessor
    double getPrinciple(){
        return principle;
    }

    double getRate(){
        return interest;
    }

    double getPeriod(){
        return years;
    }

    double getAmount(){
        return amount;
    }

    // mutator
    void setPrinciple(double p){
        principle = p;
    }

    void setRate(double i){
        interest = i;
    }

    void setPeriod(double t){
        years = t;
    }

    double maturity(){
        // n = 1
        double value = (1 + interest/(100 * n));
        amount = principle * Math.pow(value, n * years);
        return amount;
    }

    void displayTotalDeposit(){
        System.out.println("Total Deposit: " + totDeposit);
    }

    void display(){
        System.out.println("Principle: " + principle);
        System.out.println("Rate: " + interest);
        System.out.println("Period: " + years);
        System.out.println();
    }
}

class FDemo5 {
    public static void main(){
        FD fd1 = new FD(10000, 10, 3);
        FD fd2 = new FD(20000, 10, 3);
        fd1.displayTotalDeposit();
    }
}