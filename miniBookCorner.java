
public class miniBookCorner
{
    public static void main(String[] args) 
    {
        String[] categories={"Fiction","Nepali"};
        String[][] titles=new String[2][1];
        Double[][] prices=new Double[2][1];
        
        titles[0][0]="Pagalbasti";
        prices[0][0]=600.00;
        
        titles[1][0]="Sirish ko Phool";
        prices[1][0]=350.00;
        
        for (int i = 0; i < categories.length; i++) 
        {
            System.out.println("Category: " + categories[i]);

            for (int j = 0; j < titles[i].length; j++) 
            {

                if (titles[i][j] != null) {
                    System.out.println("Title: " +titles[i][j]);
                    System.out.println("Price: Rs."+prices[i][j]);
                }
            }
            System.out.print("\n");
        }
}
}
