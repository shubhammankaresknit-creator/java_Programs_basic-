package Pattern_Printing;
//1
//22
//333
//4444
public class T2 {
    public static void main(String[] args) {
        int a=4;
        for(int i=1;i<=a;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
