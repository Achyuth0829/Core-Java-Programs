package stringPrograms;


class No0fChars {

    public void chars(String str) {

        char[] ch = str.toCharArray();
        int count = 0;

        for (int i : ch) {

            count++;
  }
        System.out.println(count);

    }

}

public class NoOfCharsInString {

    public static void main(String[] args) {

        No0fChars nc = new No0fChars();
        nc.chars("Programming");
    }
}
