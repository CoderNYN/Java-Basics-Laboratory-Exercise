class Temperature { 
    public static void main(){
        int temp[] = {35, 38, 34, 35, 36, 32, 31, 28, 26, 28, 26, 25};
        int min, max;

        min = temp[0];
        max = temp[0];

        for (int i = 0; i < 12; i++){
            if (temp[i] < min){
                min = temp[i];
            }
            if (temp[i] > max){
                max = temp[i];
            }
        }

        System.out.println("Min. Temperature: " + min);
        System.out.println("Max. Temperature: " + max);

    }
}