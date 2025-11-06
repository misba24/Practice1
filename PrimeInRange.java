import java.util.Scanner;  //13
class PrimeInRange
{
  public static void main(String args[])
  {
    Scanner sc = new Scanner(System.in);
    
   System.out.println("Enter start number:");
   int start = sc.nextInt();

   System.out.println("Enter end number:");
   int end = sc.nextInt();  

	for(int num =start; num<=end; num++)
         {
           if(isPrime(num))
            {
              System.out.println(num +" ");
            }
         }
  }
       public static Boolean isPrime(int num)
       {
	 if(num <=1)
          {
              return false;
             for(int i=2; i<=num/2; i++)
             {
               if(num % i ==0)
                {
                  return false;
                }
                  return true;
             }
         }
     }
} 
 




    
 
  