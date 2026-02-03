import java.util.Scanner;
class HeatCalculator
{
    float mass,temp_ini,temp_final;
    HeatCalculator(float mass,float temp_ini,float temp_final )
    {
        this.mass=mass;
        this.temp_ini=temp_ini;
        this.temp_final=temp_final;
    }
    float heat()
    {
        return mass*(temp_final-temp_ini)*4184;
    }
}
public class Q2heat {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the mass of water:");
        float m=sc.nextFloat();
        System.out.print("Enter the value of initial Temperatue:");
        float Ti=sc.nextFloat();
        System.out.print("Enter the value of final Temperature:");
        float Tf=sc.nextFloat();
        HeatCalculator water=new HeatCalculator(m,Ti,Tf);
        System.out.println("The energy of water is "+water.heat());

    sc.close();
    }
    
    
}
