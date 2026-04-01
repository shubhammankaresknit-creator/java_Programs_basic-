package Arraysjava;

public class MinEleInArr {
    public static void main(String[] args) {
        int a[]={ 34 ,45 ,2};
        int b=a[0];

        for(int i=0;i<a.length;i++){
            if(a[i]<b){
                b=a[i];
            }else{
                b=b;
            }
        }
        System.out.println(b);
    }
    
}
