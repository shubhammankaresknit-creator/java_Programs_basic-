package Pattern_Printing;
// 1 
// A B 
// 1 2 3 
// A B C D 
// 1 2 3 4 5
public class T3 {
    public static void main(String[] args) {
        int a=5;
        int b=0;

        for(int i=1;i<=a;i++){
            if(i%2==0){
               int c=64;
               b=c;
            }else{
                int d=48;
                b=d;
            }
            for(int j=1;j<=i;j++){
                System.out.print((char)(j+b)+" ");
            }
            System.out.println();
        }
    }
    
}
