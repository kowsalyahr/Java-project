package mypackage;
public class Palindrome {
    public void run() {
        int num = 121;
        int org = num, rev = 0;
        while (num != 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }
        System.out.println(org == rev ? "Palindrome" : "Not Palindrome");
    }
}
