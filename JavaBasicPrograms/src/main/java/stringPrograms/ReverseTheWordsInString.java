package stringPrograms;

class ReverseWords {

    public void reverse(String str) {

        String res = "";
        String[] arr = str.split(" ");
        for (int i = arr.length - 1; i >= 0; i--) {

            res += arr[i] + " ";

        }

        System.out.println(res);
    }

}

public class ReverseTheWordsInString {
    public static void main(String[] args) {

        ReverseWords r = new ReverseWords();
        r.reverse("bangalore and mysore");
    }
}
