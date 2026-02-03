import java.util.Scanner;
class BMI_Calculator
{
    float weight,height;

    BMI_Calculator(float weight,float height)
    {
        this.weight=weight;
        this.height=height;
    }

    double BMI()
    {
        return (weight*0.45359237)/(height*height*0.0254*0.0254);
    }


}
public class bmicalc {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter weight in pounds:");
        float w=sc.nextFloat();
        System.out.print("Enter height in inches:");
        float h=sc.nextFloat();
        BMI_Calculator person1=new BMI_Calculator(w, h);
        System.out.println("BMI is "+person1.BMI());
        
    sc.close();
    }
       
}
