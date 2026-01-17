package stringPrograms;

class ReverseStringDemo {

    public void reverse(String str) {
        char[] ch = str.toCharArray();
        String rev = "";

        for (int i = ch.length - 1; i >= 0; i--) {
            rev += ch[i];
        }
        System.out.println(rev);

    }

}

public class ReverseWithUsingToCharArray {

    public static void main(String[] args) {

        ReverseStringDemo r = new ReverseStringDemo();
        r.reverse("programming");

    }
}
