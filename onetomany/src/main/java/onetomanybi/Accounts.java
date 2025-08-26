package onetomanybi;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Accounts {
	@Id
	private int accountNo;
	private String accountHolderName;
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn
	private Bank bank;
	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	public Accounts() {
		super();
	}
	@Override
	public String toString() {
		return "Accounts [accountNo=" + accountNo + ", accountHolderName=" + accountHolderName + "]";
	}
	public Accounts(int accountNo, String accountHolderName) {
		super();
		this.accountNo = accountNo;
		this.accountHolderName = accountHolderName;
	}
	public int getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(int accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	

}
