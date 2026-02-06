/*
 * Credit card variant with payment validation.
 * Same as CreditCard but makePayment throws on negative amount.
 */
package ooexamples;

public class CreditCardWithPaymentValidation {
  private String customer;
  private String bank;
  private String account;
  private int limit;
  protected double balance;

  public CreditCardWithPaymentValidation(String cust, String bk, String acnt, int lim, double initialBal) {
    customer = cust;
    bank = bk;
    account = acnt;
    limit = lim;
    balance = initialBal;
  }

  public CreditCardWithPaymentValidation(String cust, String bk, String acnt, int lim) {
    this(cust, bk, acnt, lim, 0.0);
  }

  public String getCustomer() { return customer; }
  public String getBank() { return bank; }
  public String getAccount() { return account; }
  public int getLimit() { return limit; }
  public double getBalance() { return balance; }

  public boolean charge(double price) {
    if (price + balance > limit)
      return false;
    balance += price;
    return true;
  }

  public void makePayment(double amount) {
    if (amount < 0)
      throw new IllegalArgumentException("Invalid Payment");
    else
      balance -= amount;
  }

  public static void printSummary(CreditCardWithPaymentValidation card) {
    System.out.println("Customer = " + card.customer);
    System.out.println("Bank = " + card.bank);
    System.out.println("Account = " + card.account);
    System.out.println("Balance = " + card.balance);
    System.out.println("Limit = " + card.limit);
  }
  public static void main(String[] args) {
    CreditCardWithPaymentValidation[] wallet = new CreditCardWithPaymentValidation[3];
    wallet[0] = new CreditCardWithPaymentValidation("John Bowman", "California Savings",
                               "5391 0375 9387 5309", 5000);
    wallet[1] = new CreditCardWithPaymentValidation("John Bowman", "California Federal",
                               "3485 0399 3395 1954", 3500);
    wallet[2] = new CreditCardWithPaymentValidation("God Bowman", "California Finance",
                               "5391 0375 9387 5309", 2500, 300);

    for (int val = 1; val <= 16; val++) {
      wallet[0].charge(3*val);
      wallet[1].charge(2*val);
      wallet[2].charge(val);
      wallet[2].makePayment(28.29);
    }

    for (CreditCardWithPaymentValidation card : wallet) {
      printSummary(card);
      while (card.getBalance() > 200.0) {
        card.makePayment(129.0);
        System.out.println("New balance = " + card.getBalance());
      }
    }
  }
}
