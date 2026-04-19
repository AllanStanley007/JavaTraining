import com.qatest.Bike;



public static class KTM extends Bike
{
    int a =0;

    @Override
    public void run()
    {
        System.out.println("KTM Bike runs in petrol");
    }

    @Override
    public void brake()
    {
        System.out.println("KTM uses By Brakes");
    }

    public void brake(int a)
    {
        this.a = a;
        System.out.println("Brake Byte = "+ a+"%");
    }

}

static void main(String[] args)
{
   KTM b1 = new KTM();
   b1.run();
   b1.brake();
   b1.brake(10);


}

