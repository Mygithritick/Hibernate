package onetomany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Orphange {

    @Id
    private String name;
    private int noOfChildren;
    private int noOfElders;
    private double expenses;

    public Orphange() {
        super();
    }

    public Orphange(String name, int noOfChildren, int noOfElders, double expenses) {
        super();
        this.name = name;
        this.noOfChildren = noOfChildren;
        this.noOfElders = noOfElders;
        this.expenses = expenses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNoOfChildren() {
        return noOfChildren;
    }

    public void setNoOfChildren(int noOfChildren) {
        this.noOfChildren = noOfChildren;
    }

    public int getNoOfElders() {
        return noOfElders;
    }

    public void setNoOfElders(int noOfElders) {
        this.noOfElders = noOfElders;
    }

    public double getExpenses() {
        return expenses;
    }

    public void setExpenses(double expenses) {
        this.expenses = expenses;
    }

    @Override
    public String toString() {
        return "Orphange [name=" + name + ", noOfChildren=" + noOfChildren + ", noOfElders=" + noOfElders
                + ", expenses=" + expenses + "]";
    }
}
