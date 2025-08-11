class sample extends Thread
   {
    public void run()
	{
	 System.out.println("Inside method");
	}
   }
class tre2
   {
    public static void main(String[] args)
	{
	 sample obj1=new sample();
	 obj1.start();	
	}
   }