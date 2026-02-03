import java.util.Scanner;
class Rectangle
{
    float x_coord,y_coord,width,height;

    Rectangle(float x_coord,float y_coord,float width,float height)
    {
        this.x_coord=x_coord;
        this.y_coord=y_coord;
        this.width=width;
        this.height=height;
    }
    boolean contains(Rectangle r)
     {
        return(Math.abs(this.x_coord-r.x_coord)<=(this.width/2-r.width/2) && Math.abs(this.y_coord-r.y_coord)<=(this.height/2-r.height/2));
     }
     boolean overlaps(Rectangle r)
     {
        return(Math.abs(this.x_coord-r.x_coord)<(this.width/2+r.width/2) && Math.abs(this.y_coord-r.y_coord)<(this.height/2+r.height/2));
     }

}
public class TwoRectangles {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter R1's x-,y-coordinates,width,and height:");
        Float x1=sc.nextFloat();
        Float y1=sc.nextFloat();
        Float w1=sc.nextFloat();
        Float h1=sc.nextFloat();
        
        Rectangle R1=new Rectangle(x1, y1, w1, h1);

        System.out.print("Enter R2's x-,y-coordinates,width,and height:");
        Float x2=sc.nextFloat();
        Float y2=sc.nextFloat();
        Float w2=sc.nextFloat();
        Float h2=sc.nextFloat();
        
        Rectangle R2=new Rectangle(x2, y2, w2, h2);

        if(R1.contains(R2))
        {
            System.out.println("R2 is inside R1");
        }

        else if(R1.overlaps(R2))
        {
            System.out.println("R2 overlaps R1");
        }
        else{
            System.out.println(("R2 doesnt overlap R1"));
        }
   
    sc.close();
    }
    
    
}
