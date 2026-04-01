package Pattern_Printing;
// 1
// 13
// 135
// 1357
public class T4 {
    public static void main(String[] args) {
        int a=4;
        int n=1;

        for(int i=1;i<=a;i++){
              
            for(int j=1;j<=i;j++){
             
                System.out.print(n+" ");
               n=n+2;
            }
            System.out.println();
        }
    }
}
