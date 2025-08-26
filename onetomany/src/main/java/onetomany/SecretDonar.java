package onetomany;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class SecretDonar {

    @Id
    private String aliasName;
    private String name;
    private double donatedAmount;

    @OneToMany(fetch = FetchType.EAGER)
    private List<Orphange> orphanges;

    public SecretDonar() {
        super();
    }

    public SecretDonar(String aliasName, String name, double donatedAmount) {
        super();
        this.aliasName = aliasName;
        this.name = name;
        this.donatedAmount = donatedAmount;
    }

    public String getAliasName() {
        return aliasName;
    }

    public void setAliasName(String aliasName) {
        this.aliasName = aliasName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDonatedAmount() {
        return donatedAmount;
    }

    public void setDonatedAmount(double donatedAmount) {
        this.donatedAmount = donatedAmount;
    }

    public List<Orphange> getOrphanges() {
        return orphanges;
    }

    public void setOrphanges(List<Orphange> orphanges) {
        this.orphanges = orphanges;
    }

    @Override
    public String toString() {
        return "SecretDonar [aliasName=" + aliasName + ", name=" + name + ", donatedAmount=" + donatedAmount + "]";
    }
}
