package Pattern_Printing;
//       * 
//     * *
//   * * *
// * * * *
public class T5 {
    public static void main(String[] args) {
        int a=4;
    
        for(int i=1;i<=a;i++){
            for(int j=1;j<=a;j++){
                if((i+j)>a){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
        }
            System.out.println();
        }
    }
    
}
