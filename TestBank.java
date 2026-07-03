public class TestBank {
    public static void main(String[] args) {

        SavingsAccount sa = new SavingsAccount("SA001", 1000, 10);
        CurrentAccount ca = new CurrentAccount("CA001", 500, 300);

        sa.deposit(200);
        ca.deposit(300);

        sa.withdraw(500);
        ca.withdraw(900); // allowed due to overdraft

        sa.addInterest();

        Customer c = new Customer("Dan");
        c.addAccount(sa);
        c.addAccount(ca);

        System.out.println(sa.generateStatement());
        System.out.println("-------------------");
        System.out.println(ca.generateStatement());
        System.out.println("-------------------");
        System.out.println("Total Worth: " + c.totalWorth());
    }
}