class FirstBAsecPRogram
{
	public static void main(String[] args) {
		
           try
           {
		 System.out.println(10/0);

           }
           //Sytsem.out.println();
           catch(Exception e)
           {
           	e.printStackTrace();
           	System.out.println(e.getMessage());
           }
	}
}