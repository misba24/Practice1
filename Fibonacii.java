import java.util.*;  //0 1 1 2  3 5 8
class Fibonacii
{
 public static void main(String args[])
 {

 int n =7;
 int a =0;
 int b =1;

for(int i=0; i<=n; i++)
{
   int fib = a+b;
   a=b;
   b=fib;
   System.out.println(fib);
}

    
 }
} 
  