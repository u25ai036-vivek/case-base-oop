import java.util.Scanner;
class LengthCalc
{
    double v,a;
    LengthCalc(double v,double a)
    {
        this.v=v;
        this.a=a;
    }

    double Length()
    {
        return (v*v)/(2*a);
    }
}

public class Q2length_runway {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of final velocity:");
        Double v=sc.nextDouble();
        System.out.print("Enter the value of acceleration:");
        Double a=sc.nextDouble();
        LengthCalc obj1=new LengthCalc(v,a);
        System.out.println("The minimum length if the runway is: "+obj1.Length());
        
    sc.close();
    }
    
    
}
