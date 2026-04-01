package Pattern_Printing;

public class Par2 {
    public static void main(String[] args) {
        int n=5;
        int a=n-1;
        int b=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=a;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=b;j++){
                System.out.print(j+" ");
            }
            a--;
            b+=2;
            System.out.println();
        }
    }
}
