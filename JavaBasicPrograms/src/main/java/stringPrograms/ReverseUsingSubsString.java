package stringPrograms;

class ReverseUsingSS{

    public void reverse(String str){
        String rev = "";

        for(int i=str.length()-1; i>=0; i--){
            rev += str.substring(i, i+1);
        }
        System.out.println(rev);
    }

}

public class ReverseUsingSubsString {
    public static void main(String[] args) {

        ReverseUsingSS ress = new ReverseUsingSS();
        ress.reverse("elephant");
    }
}
