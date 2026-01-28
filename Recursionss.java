public class Recursionss {
    public static void PrintIncre(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
          PrintIncre(n-1);
        System.out.println(n);
      
    }
    public static void main(String[] args){
        int n=10;
        PrintIncre(10);
    }
    