public class pattern{
  public static void main(String[] args){
    int i,j,n=5;
    for(i=1;i<=n; i++){
      for(j=i;j<n; j++){
        System.out.println(" "){
        }
        for( j=1;j<=(2*i-1); j++){
          if(j==1 || j==(2*-1)){
            System.out.println("*");
          }else{
            System.out.println(" ");
          }
          System.out.println();
        }
        for(i=n-1;i>=1;i--){
          for(j=n;j>i;j--){
            System.out.println(" ");
          }
          for(j=1;j<=(2*i-1);j++){
            if(j==1 || j==(2*-1)){
              System.out.println("*");
            }else{
              System.out.println(" ");
            }
            System.out.println();
          }
        }
      }
