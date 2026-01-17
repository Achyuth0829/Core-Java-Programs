package stringPrograms;

public class InvertedStringTriangle {

    public static void main(String[] args) {

        InvertedTriangle is = new InvertedTriangle();
        is.invert("PROGRAMMING");
    }
}

class InvertedTriangle{

    public void invert(String str){

        for(int i=str.length(); i>=0; i--){
            for(int j=0; j<i; j++){
                System.out.print(str.charAt(j));
            }
            System.out.println();
        }

    }

}
