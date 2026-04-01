package Pattern_Printing;
//       A 
//     B B
//   C C C
// D D D D
public class T8 {
    public static void main(String[] args) {
        int a=4;

        for(int i=1;i<=a;i++){
            for(int j=1;j<=a-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print((char)(64+i)+" ");
            }
            System.out.println();
        }
    }
}
