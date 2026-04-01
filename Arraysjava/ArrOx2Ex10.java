package Arraysjava;
//multiply odd indexed elements by2 and add 10 to even indexed element
public class ArrOx2Ex10 {
    public static void main(String[] args) {
        int a[]={10,20,30,40,50};
         

        for(int i=0;i<a.length;i++){
            if(i%2==0){
                System.out.print(a[i]+10+" ");
            }else{
                System.out.print((a[i]*2)+" ");
            }
        }
    }
    
}
