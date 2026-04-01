package Pattern_Printing;
// a b c d 
// a b c d this pattern printing problem
// a b c d
// a b c d

public class P3_ABCD {
    public static void main(String[] args) {
        
        int row=3;
        int col=5;

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
    }
    
}
