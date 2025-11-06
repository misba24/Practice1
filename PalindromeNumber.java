
//121
import java.util.*;  
class PalindromeNumber
{
  public static void main(String args[])
  {

  int n = 14641;
  int rev = 0;
  int temp = n;
 

  while(n !=0)
 {
   int rem = n%10;     
   rev = (rev *10) + rem;
   n = n/10;
}

 if(temp==rev)
{
  System.out.println("palindrome");
}

else{
	System.out.println("not palindrome");
    }
}
}
 




    
 
  