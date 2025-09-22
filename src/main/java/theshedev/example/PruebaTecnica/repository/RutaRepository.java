package theshedev.example.PruebaTecnica.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import theshedev.example.PruebaTecnica.entity.Ruta;

public interface RutaRepository extends JpaRepository<Ruta, Long> {
}
