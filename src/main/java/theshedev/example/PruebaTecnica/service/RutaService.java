package theshedev.example.PruebaTecnica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import theshedev.example.PruebaTecnica.entity.Ruta;
import theshedev.example.PruebaTecnica.repository.RutaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class RutaService {

    @Autowired
    private RutaRepository rutaRepository;

    public List<Ruta> obtenerTodas() {
        return rutaRepository.findAll();
    }

    public Ruta crear(Ruta ruta) {
        return rutaRepository.save(ruta);
    }

    public Optional<Ruta> obtenerPorId(Long id) {
        return rutaRepository.findById(id);
    }

    public Ruta actualizar(Long id, Ruta datos) {
        Ruta r = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada"));

        r.setOrigen(datos.getOrigen());
        r.setDestino(datos.getDestino());
        r.setDistanciaKm(datos.getDistanciaKm());
        r.setDuracionEstimada(datos.getDuracionEstimada());
        r.setSupermercado(datos.getSupermercado());

        return rutaRepository.save(r);
    }

    public void eliminar(Long id) {
        rutaRepository.deleteById(id);
    }
}
