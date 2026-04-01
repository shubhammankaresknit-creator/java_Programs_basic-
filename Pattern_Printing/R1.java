package Pattern_Printing;

public class R1 {
    public static void main(String[] args) { 
    int a=4;

    for(int i=1;i<=a;i++){
     for(int j=1;j<=a-i;j++){
        System.out.print("  ");
     }
     for(int j=1;j<=a;j++){
        System.out.print("* ");
     }
     
     System.out.println();
    }
}
}
