class sample extends Thread
   {
    Thread t = new Thread();
    public void run()
	{
 	 try
	  {
 	 for(int i=0;i<10;i++)
	    {
	     System.out.println(i);
	     t.sleep(1000);  //delays output by 1 sec here we need to use try catch else it throws error
	    }
	  }catch(Exception d){}
	}
   }
class thread4
   {
    public static void main(String[] args)
	{
	 sample obj=new sample();
	 obj.start();
	}
   }
 
	  
