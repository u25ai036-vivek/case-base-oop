public class pyramid {
    public static void main(String[] args) {
        for(int i=0;i<8;i++)
        {
            for(int sp=7-i;sp>0;sp--)
            {
                    System.out.print("  ");

            }

            for(int j=0;j<=i;j++)
            {
                System.out.print(Math.powExact(2, j)+" ");
            }
            for(int k=i;k>0;k--)
            {
                System.out.print(Math.powExact(2,k-1)+" ");
            }
            System.out.println();
        }
    }
    
}
