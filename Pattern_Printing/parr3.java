package Pattern_Printing;

// 1 1 1 1 1 1 1 
// 1 2 2 2 2 2 1
// 1 2 3 3 3 2 1
// 1 2 3 4 3 2 1
// 1 2 3 3 3 2 1
// 1 2 2 2 2 2 1
// 1 1 1 1 1 1 1
public class parr3 {
    public static void main(String[] args) {
        int a=4;
     

        for(int i=1;i<=2*a-1;i++){
            for(int j=1;j<=2*a-1;j++){

                int b = i;
                int c = j;
                if(i>a){
                 b =2*a-i;
                }

                if(j>a){
                    c =2*a-j;
                }

               if(b<c){
                System.out.print(b+" ");
               }else{
                System.out.print(c+" ");
               }
                 
            }
            System.out.println();
        }
    }
}
