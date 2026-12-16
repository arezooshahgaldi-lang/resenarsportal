package se.arezoo.resenarsportal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String linje;

    @NotNull @Min(1) @Max(5)
    private Integer punktlighet;

    @NotNull @Min(1) @Max(5)
    private Integer trangsel;

    @NotNull @Min(1) @Max(5)
    private Integer renlighet;

    @NotNull @Min(1) @Max(5)
    private Integer bemotande;

    @NotNull @Min(1) @Max(5)
    private Integer helhetsbetyg;

    @Size(max = 500)
    private String kommentar;

    private LocalDateTime skapad;

    @PrePersist
    void sattDatum() {
        skapad = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLinje() {
        return linje;
    }

    public void setLinje(String linje) {
        this.linje = linje;
    }

    public Integer getPunktlighet() {
        return punktlighet;
    }

    public void setPunktlighet(Integer punktlighet) {
        this.punktlighet = punktlighet;
    }

    public Integer getTrangsel() {
        return trangsel;
    }

    public void setTrangsel(Integer trangsel) {
        this.trangsel = trangsel;
    }

    public Integer getRenlighet() {
        return renlighet;
    }

    public void setRenlighet(Integer renlighet) {
        this.renlighet = renlighet;
    }

    public Integer getBemotande() {
        return bemotande;
    }

    public void setBemotande(Integer bemotande) {
        this.bemotande = bemotande;
    }

    public Integer getHelhetsbetyg() {
        return helhetsbetyg;
    }

    public void setHelhetsbetyg(Integer helhetsbetyg) {
        this.helhetsbetyg = helhetsbetyg;
    }

    public String getKommentar() {
        return kommentar;
    }

    public void setKommentar(String kommentar) {
        this.kommentar = kommentar;
    }

    public LocalDateTime getSkapad() {
        return skapad;
    }

    public void setSkapad(LocalDateTime skapad) {
        this.skapad = skapad;
    }
}
