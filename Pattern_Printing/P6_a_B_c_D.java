package Pattern_Printing;
//aaaa
//BBBB
//cccc
//DDDD

public class P6_a_B_c_D {
    
    public static void main(String[] args) {
        int row=4;
        int col=4;
        int b=0;

        for(int i=1;i<=row;i++){
            if(i%2==0){
                int a=64;
                b=a;
            }else{
                 int a=96;
                 b=a;
            }
            
            for(int j=1;j<=col;j++){
System.out.print((char)(b+i)+" ");
            }
            System.out.println();
        }
    }
}
