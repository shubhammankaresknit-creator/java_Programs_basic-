package Pattern_Printing;
// 1 
// 0 1 
// 1 0 1 
// 0 1 0 1 
public class HR5 {
    public static void main(String[] args) {
        int a=4;

        for(int i=1;i<=a;i++){
            for(int j=1;j<=i;j++){
                int c=j+i;
                if(c%2==0){
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
    
}
