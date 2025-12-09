import java.util.Scanner;
interface PaymentMethod
{
    void makePayment();
}
abstract class payment implements PaymentMethod
{
    double amount;
    payment(double amount)
    {
        this.amount = amount;
    }
    public abstract void makePayment();
    void getReciept()
    {
        System.out.println("The Payment Of Amount " + amount + "Has Been Done Succesfully");
    }
}
class DebitCard extends payment
{
  DebitCard(double amount)
  {
    super(amount);
  }
  public void makePayment()
  {
    System.out.println("The Payment of Amount " + amount + "Has Been Done Using Debit Card.");
  }
}
class CreditCard extends payment
{
  CreditCard(double amount)
  {
    super(amount = amount + amount*0.10);
  }
  public void makePayment()
  {
    System.out.println("The Payment of Amount " + amount + "Has Been Done Using Credit Card.");
  }
}
class UPI extends payment
{
  UPI(double amount)
  {
    super(amount = amount - amount*0.05);
  }
  public void makePayment()
  {
    System.out.println("The Payment of Amount " + amount + "Has Been Done Using UPI.");
  }
}
class Wallet extends payment
{
  Wallet(double amount)
  {
    super(amount = amount - 50 );
  }
  public void makePayment()
  {
    System.out.println("The Payment of Amount " + amount + "Has Been Done Using Wallet.");
  }
}
class NetBanking extends payment
{
  NetBanking(double amount)
  {
    super(amount);
  }
  public void makePayment()
  {
    System.out.println("The Payment of Amount " + amount + "Has Been Done Using Net Banking.");
  }
}
public class banking
{
  public static void main(String[]args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter The Amount :");
    double amount = sc.nextDouble();
    System.out.println("Enter The Choice :");
    System.out.println("1.Debit Card");
    System.out.println("2.Credit Card (10 % Charges Extra)");
    System.out.println("3.UPI (5 % Cashback)");
    System.out.println("4.Wallet(Flat 50 off)");
    System.out.println("5.Net Banking");
    int choice = sc.nextInt();
    payment p = null;
    switch(choice) 
    {
      case 1 : 
      p = new DebitCard(amount);
      break;

      case 2 : 
      p = new CreditCard(amount);
      break;

      case 3 : 
      p = new UPI(amount);
      break;

      case 4 : 
      p = new Wallet(amount);
      break;

      case 5 : 
      p = new NetBanking(amount);
      break;

      default:
      System.out.println("Invalid Option .");
      break;
    }
    p.makePayment();
    p.getReciept();
    sc.close();
  }
}