import java.util.Scanner;

public class TaxMain
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("-Property Tax Menu-");

        int ch=0;
        while(true)
        {
            System.out.println("Select City :1.Ahmedabad 2.Surat 3.Rajkot");
            System.out.println("Enter Your Choice(1-3) :");
            if(sc.hasNextInt())
            {
                ch=sc.nextInt();
                if(ch >=1 && ch <=3)
                {
                    break;
                }
                System.out.println("Invalid choice! Please Enter 1,2,or3.");
                sc.nextLine();
            }     
        }
        double area=0;
        while(true)
        {
            System.out.println("Enter Property Area :");
            if(sc.hasNextDouble())
            {
                area=sc.nextDouble();
                if(area >0)
                {
                    break;
                }
                System.out.println("Please enter a positive number");
                sc.nextLine();
            }
        }
        TaxSystem tax = Taxdemo.gettax(ch,area);
        if(tax!=null)
        {
            System.out.println("Tax Result :");
            System.out.println("City Name :" + tax.getcityname());
            System.out.println("Total Tax :" + tax.calculatetax());
        }
        else
        {
            System.out.println("Invalid choice ");
        }
        sc.close();       
    }
}