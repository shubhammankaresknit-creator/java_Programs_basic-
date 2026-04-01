package Pattern_Printing;
//AAAA
//BBBB
//CCCC
//DDDD    
public class P5_AAAA {
    public static void main(String[] args) {
        int row=4;
        int col=4;

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
    }
    
}
