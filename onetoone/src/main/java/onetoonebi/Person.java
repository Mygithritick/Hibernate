package onetoonebi;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;

@Entity
public class Person {
    @Id
    private long mobileNo;
    private String name;
    private String address;

    @OneToOne
    @JoinColumn(name = "aadhar_id")
    // Person is the owning side of the relationship.
    // The foreign key (aadhar_id) will be present in the Person table.
    private Aadhar aadhar;

    public Person() {}

    public Person(long mobileNo, String name, String address) {
        this.mobileNo = mobileNo;
        this.name = name;
        this.address = address;
    }

    public long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(long mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Aadhar getAadhar() {
        return aadhar;
    }

    public void setAadhar(Aadhar aadhar) {
        this.aadhar = aadhar;
    }

    @Override
    public String toString() {
        return "Person [mobileNo=" + mobileNo + ", name=" + name + ", address=" + address + "]";
    }
}
