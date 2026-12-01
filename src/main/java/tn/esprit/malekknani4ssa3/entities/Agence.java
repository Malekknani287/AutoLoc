package tn.esprit.malekknani4ssa3.entities;
import java.util.Set;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
    @OneToMany(mappedBy = "agence")
    @JsonIgnore
    @ToString.Exclude
    private Set<Vehicule> vehicules;

    @OneToMany(mappedBy = "agence")
    @JsonIgnore
    @ToString.Exclude
    private Set<Employe> employes;
}