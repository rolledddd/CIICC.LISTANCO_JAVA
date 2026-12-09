public class Palindrome {
    public static void main(String[] args) {
        String reverseString = "level";
        String newReverseString = "";
        for(int i = reverseString.length() -1; i>=0; i--) {
            newReverseString += reverseString.charAt(i);
        }
        if (reverseString.equals(newReverseString)){
            System.out.println("The String is Palindrome");
        }else {
            System.out.println("not Palindrome");
        }
    }
    
}
