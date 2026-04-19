public class Exceptions
{
    static void main(String[] args) {
        handlearithmeticoperations(1);
        handlenullpointer(null);
    }

    private static void handlenullpointer(String a)
    {
        try
        {
            System.out.println(a.length());
        }
        catch (NullPointerException e)
        {
            System.out.println(e);
        }
    }

    public static void handlearithmeticoperations(int number)
    {
        try
        {
        int a = number/0;
        }
        catch (ArithmeticException e)
        {
          e.printStackTrace();
        } catch (Exception e)
        {
            System.out.println();
            e.printStackTrace();
        }

    }
}
