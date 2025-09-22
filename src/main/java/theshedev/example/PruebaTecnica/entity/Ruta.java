package theshedev.example.PruebaTecnica.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origen;

    private String destino;

    private Double distanciaKm;

    private String duracionEstimada;

    @ManyToOne
    @JoinColumn(name = "supermercado_id")
    private Supermercado supermercado;

}
