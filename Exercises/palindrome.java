class palindrome{
    public static void main(){
        String word = "121";
        String reverse = "";
        int size = word.length();

        for (int i = 1; i <= size; i++){
            char value = word.charAt(size - i);
            reverse = reverse + value;
        }

        boolean run = word.equals(reverse);
        if (run){
            System.out.println(word + " Word is Palindrome");
        }

        if (!run){
            System.out.println(word + " Word is not Palindrome");
        }
    }
}