package Pattern_Printing;
//       *
//     * * *
//   * * * * *
// * * * * * * *
//   * * * * *
//     * * *
//       *
public class parr1 {
    public static void main(String[] args) {
int a=4;
int b=a-1;
int c=1;

for(int i=1;i<=a;i++){
    for(int j=1;j<=b;j++){
        System.out.print("  ");
    }
    for(int j=1;j<=c;j++){
        System.out.print("* ");
    }
    b--;
    c+=2;
    System.out.println( );
  }
 b=1;
 c=2*a-3;

for(int i=1;i<=a;i++){
    for(int j=1;j<=b;j++){
        System.out.print("  ");
    }
    for(int j=1;j<=c;j++){
        System.out.print("* ");
    }
    b++;
    c-=2;
    System.out.println( );
  }

 }
}
