import java.util.*;
class Swap
{
 public static void main(String args[])
 {
  int a = 10;
  int b = 20;

   System.out.println(a + " " + b + "before");
 
    a = a+b;
    b = a-b;
    a = a-b;
 
  System.out.println(a + " " + b + "after");
 }
} 
  