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
		 t.sleep(1000);
		}
	   }catch(Exception e){}
	}
  }
class thread7
   {
    public static void main(String[] args) throws InterruptedException
	{
	 sample s1=new sample();
	 sample s2=new sample();
	 sample s3=new sample();
	 s1.start();
	 s1.join();

	 s2.start();
	 s2.join();

	 s3.start();
	 s3.join();
	}
   }
	 