package Arraysjava;

public class MaxEleInArr {
    public static void main(String[] args) {
        int a[] ={ 34 , 45 ,35 , 32 ,2};
        int b=a[0];

        for(int i=0;i<a.length;i++){
    if(a[i]>b){
        b=a[i];
    }else{
        b = b;
    }
            
        }
        System.out.println(b);
    }
    
}
