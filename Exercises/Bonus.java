class Bonus{
    public static void main(){
        double sales[] = {8000, 10000, 50000, 15000, 2000};
        double rate = 0;
        double incentive, avg;
        double total = 0;
        
        for (int i = 0; i < 5; i++){
            if (sales[i] <= 10000){
                rate = 10;
            }
            else if (sales[i] > 30000){
                rate = 20;
            }
            else {
                rate = 15;
            }

            incentive = sales[i] * (rate / 100);
            total += sales[i];

            System.out.println("Sales Person: " + (i + 1));
            System.out.println("Weekly Sale: " + sales[i]);
            System.out.println("Incentive: " + incentive);
            System.out.println();
        }

        avg = total / 7.0;
        System.out.println("Avg. Daily Sales: " + avg);
        System.out.println("Total Sales: " + total);
    }
}