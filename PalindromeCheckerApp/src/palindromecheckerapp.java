public class palindromecheckerapp {
    /**
     *Use Case 2: Hardcoded Palindrome Validation
     *
     * @author Developer
     * @Version 1.0
     */
    public static void main(String[] args){
       String input ="madam";
       boolean isPalindrome = true;
       for(int i=0;i<input.length()/2;i++){
           if (input.charAt(i)!=input.charAt(input.length()-1-i)){
               isPalindrome=false;
               break;
           }
       }
 System.out.println("input text : "+input);
       System.out.println("is it a palindrome: "+isPalindrome);


    }
}
