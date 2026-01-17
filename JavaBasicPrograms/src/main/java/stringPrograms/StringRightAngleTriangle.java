package stringPrograms;

public class StringRightAngleTriangle {

    public static void main(String[] args) {
        StringTriangle tri = new StringTriangle();

        tri.triangle("programming");
    }
}

class StringTriangle{

    public void triangle(String str){

        for(int i=0; i<str.length(); i++){
            for(int j=0; j<=i; j++){
                System.out.print(str.charAt(j)+" ");
            }
            System.out.println();
        }

    }

}
