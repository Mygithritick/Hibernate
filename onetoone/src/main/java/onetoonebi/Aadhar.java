package onetoonebi;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Aadhar {
    @Id
    @Column(name = "aadharId")
    private long aadharID;

    @OneToOne(mappedBy = "aadhar",cascade=CascadeType.MERGE)
    // This side is inverse because Aadhar is independent.
    // It does NOT own the foreign key, Person does.
    //“I am not the owner of the relationship. Look at the aadhar field inside Person class — it owns the foreign key.”
    private Person person;

    public Aadhar() {}

    public Aadhar(long aadharID) {
        this.aadharID = aadharID;
    }

    public long getAadharID() {
        return aadharID;
    }

    public void setAadharID(long aadharID) {
        this.aadharID = aadharID;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    @Override
    public String toString() {
        return "Aadhar [aadharID=" + aadharID + "]";
    }
}
