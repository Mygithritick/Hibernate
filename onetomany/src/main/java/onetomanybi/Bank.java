package onetomanybi;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Bank {
	@Id
	private String bankname;
	private int noOfBranches;
	@OneToMany(mappedBy="bank",fetch=FetchType.EAGER,cascade= {CascadeType.PERSIST,CascadeType.REMOVE})
	private List<Accounts>accounts;
	public List<Accounts> getAccounts() {
		return accounts;
	}
	public void setAccounts(List<Accounts> accounts) {
		this.accounts = accounts;
	}
	public String getBankname() {
		return bankname;
	}
	public void setBankname(String bankname) {
		this.bankname = bankname;
	}
	public int getNoOfBranches() {
		return noOfBranches;
	}
	public void setNoOfBranches(int noOfBranches) {
		this.noOfBranches = noOfBranches;
	}
	public Bank() {
		super();
	}
	public Bank(String bankname, int noOfBranches) {
		super();
		this.bankname = bankname;
		this.noOfBranches = noOfBranches;
	}
	@Override
	public String toString() {
		return "Bank [bankname=" + bankname + ", noOfBranches=" + noOfBranches + "]";
	}
	
	

}
