public class Account {

    private int accountNumber;
    private String accountHolder;
    private double initialDeposit;
    private double accountBalance;

    //getter e setter accountHolder
    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    //----

    //getter accountNumber
    public int getAccountNumber() {
        return accountNumber;
    }
    //----

    //getter e setter initialDeposit
    public double getInitialDeposit() {
        return initialDeposit;
    }

    public void setInitialDeposit(double initialDeposit) {
        this.initialDeposit = initialDeposit;
        if(initialDeposit > 0){
          this.accountBalance += initialDeposit;
        };
    }
    //----

    //constructor
    public Account( int accountNumber, String accountHolder, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.initialDeposit = initialDeposit;
        deposit(initialDeposit);
    }

    public Account( int accountNumber, String accountHolder) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
    }
    //----

    //metodos
    public double deposit(double depositValue){
        return accountBalance += depositValue;
    }

    public double withdraw(double withdrawValue){
        return accountBalance -= (5 + withdrawValue);
    }

    public String responseToString(){
        return "Account: "
                + this.accountNumber
                + ", "
                + "Holder: "
                + this.accountHolder
                + ", "
                + "Balance: $ "
                + String.format("%.2f", this.accountBalance);
    }
    //----
}
