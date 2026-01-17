package stringPrograms;

class CheckPlindriome {

    public void palindrome(String str) {
        boolean bln = true;
        int start = 0;
        int last = str.length() - 1;

        for (int i = 0; i <= 0; i++) {

            if (str.charAt(start) != str.charAt(last)) {

                bln = false;

            }
            start++;
            last--;

            if (bln == true) {
                System.out.println("Given string is palindrome");
            }
        }


    }

}

public class CheckPalindromeDemo {

    public static void main(String[] args) {

        CheckPlindriome palin = new CheckPlindriome();
        palin.palindrome("dad");
    }
}
