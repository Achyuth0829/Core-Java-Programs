package stringPrograms;

class CountChars{

    public void charsCount(String str){

        int count =0;
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)!=32){
                count++;
            }
        }
        System.out.println(count);

    }

}

public class CoutCharsInTheGivenSetOfString {

    public static void main(String[] args) {

        CountChars ch = new CountChars();
        ch.charsCount("bangalore is capital");
    }
}
