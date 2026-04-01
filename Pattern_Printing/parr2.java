package Pattern_Printing;

public class parr2 {
    public static void main(String[] args) {
        int a=5;
       
        int c=1;
        
for(int i=1;i<=2*a-1;i++){
    System.out.print("* ");
}
System.out.println();
        for(int i=1;i<=a-1;i++){
            for(int j=1;j<=a-i;j++){
                System.out.print("* ");
            }
       
            for(int j=1;j<=c;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=a-i;j++){
                System.out.print("* ");
            }
           
           c += 2;
        System.out.println();
        }
    }
}
