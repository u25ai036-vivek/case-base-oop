import java.util.Scanner;
class Acceleration
{
    double vi,vo,t;
    Acceleration(double vi,double vo,double t)
    {
        this.vi=vi;
        this.vo=vo;
        this.t=t;
    }

    double avg_acceleration()
    {
        return (vo-vi)/t;
    }
}

public class Q1acceleration {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of starting velocity:");
        Double u=sc.nextDouble();
        System.out.print("Enter the value of final velocity:");
        Double v=sc.nextDouble();
        System.out.print("Enter the value of time taken:");
        Double t=sc.nextDouble();
        Acceleration obj1=new Acceleration(u,v,t);
        System.out.println("The average acceleration of the object is "+obj1.avg_acceleration());
    
    sc.close();
    }
    
}
