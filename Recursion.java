
class Recursion{
    public static void main (String[] args){
         int n=5;
         if(n<0){
            System.out.println("Factorial is not possible for -ve numbers");

         }
         if(n==0||n==1){
            return 1;
         }
         return n*fact(n-1)
    }
}