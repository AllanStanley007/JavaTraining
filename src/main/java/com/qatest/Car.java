package com.qatest;

public class Car
{
   String Brand;
   String Name;
   int Amount;
   double Weight;

   public static void accelerate()
{
    System.out.println("Accelerate the car");
}

    public static void start ()
    {
        System.out.println("Start the car");
    }


    void Brandname(String Brand)
   {
       this.Brand = Brand;
   }

   void Name(String Name)
   {
       this.Name = Name;
   }

   void Amount(int Amount)
   {
        this.Amount = Amount;
   }

   void Weight(double Weight)
   {
        this.Weight = Weight;
   }

   void Display()
   {
       System.out.println("The Brand Name of the car : " + Brand );
       System.out.println("The Name of the car : " + Name );
       System.out.println("The Amount of the car : " + Amount );
       System.out.println("The Weight of the car : " + Weight );
   }


}


    /*
   static void main(String[] args) {
        String Carname = "i20";
        int Carprize = 1000000;
        double Carweight = 707.87;
        char Carlogo = 'H';
        boolean IndianVehicle = true;
        System.out.println(Carname);
        System.out.println(Carprize);
        System.out.println(Carweight);
        System.out.println(Carlogo);
        System.out.println("Is Vehicle in Indian marker =" + IndianVehicle);
        }
        */

