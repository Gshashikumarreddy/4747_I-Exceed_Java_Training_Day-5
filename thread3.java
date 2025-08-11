class sample extends Thread
   {
    Thread t= new Thread(this);
    sample()
	{
	 new Thread(this).start();
	}
    public void run()
	{
	 t.setName("Class Thread");
	 System.out.println("Inside class "+t.getName());
	}
   }
class thread3
   {
    public static void main(String[] args)	
	{
	 Thread t=Thread.currentThread();
	 System.out.println("Name of thread "+t.getName());
	 sample obj1=new sample();
	
	}
   }