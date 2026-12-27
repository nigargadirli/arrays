
public class BankAccount{
    private String ownerName;
    private final String accountNumber;
    private double balance;
    public BankAccount(String ownerName, String accountNumber){
        setOwnerName(ownerName);
        this.accountNumber=accountNumber;
        this.balance=0;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public void setOwnerName(String ownerName){
        if (ownerName==null || ownerName.trim().isEmpty()){
            System.out.println("ad bos ola bilmez");
        }
        else{
            this.ownerName=ownerName;
        }
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if (amount<=0){
            System.out.println("mebleg sifirdan boyuk olmalidi");
        }
        else{
            balance=balance+amount;
            System.out.println(amount + " AZN hesaba elave edildi");
        }
    }
    public void withdraw(double amount){
        if (amount<=0){
            System.out.println("mebleg musbet olmalidi");
        }
        else if(amount>balance){
            System.out.println("balansda kifayet qeder pul yoxdu");
        }
        else{
            balance=balance-amount;
            System.out.println(amount + " AZN hesabdan cixarildi");
        }
    }
    public void showInfo(){
        System.out.println("Hesab sahibi: " +ownerName);
        System.out.println("Hesab nomresi: " +accountNumber);
        System.out.println("Balans: " +balance);
    }
}
