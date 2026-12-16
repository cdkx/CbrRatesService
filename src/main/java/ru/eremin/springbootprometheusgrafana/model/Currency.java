package ru.eremin.springbootprometheusgrafana.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;


@Entity
@Table(name = "currency")
public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "currency_seq")
    @SequenceGenerator(
            name = "currency_seq",
            sequenceName = "currency_id_seq",
            allocationSize = 50  // ДОЛЖЕН совпадать с batch_size!
    )
    private Long id;

    @Column(name = "cbr_id", unique = true, nullable = false)
    private String cbrId;

    @Column(name = "char_code", nullable = false)
    private String charCode;

    @Column(name = "num_code")
    private String numCode;

    @Column(name = "name")
    private String name;

    public Currency(String numCode, Long id, String cbrId, String charCode, String name) {
        this.numCode = numCode;
        this.id = id;
        this.cbrId = cbrId;
        this.charCode = charCode;
        this.name = name;
    }

    public Currency() {
    }

    public String getNumCode() {
        return numCode;
    }

    public void setNumCode(String numCode) {
        this.numCode = numCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCbrId() {
        return cbrId;
    }

    public void setCbrId(String cbrId) {
        this.cbrId = cbrId;
    }

    public String getCharCode() {
        return charCode;
    }

    public void setCharCode(String charCode) {
        this.charCode = charCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Currency other
                && getId() != null
                && getId().equals(other.getId());
    }

    @Override
    public int hashCode() {
        return Currency.class.hashCode();
    }
}
