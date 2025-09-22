package theshedev.example.PruebaTecnica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import theshedev.example.PruebaTecnica.entity.Supermercado;
import theshedev.example.PruebaTecnica.service.SupermercadoService;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/supermercados")
public class SupermercadoController {

    @Autowired
    private SupermercadoService supermercadoService;

    @GetMapping
    public List<Supermercado> obtenerTodos() {
        return supermercadoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Optional<Supermercado> obtenerPorId(@PathVariable Long id) {
        return supermercadoService.obtenerPorId(id);
    }

    @PostMapping
    public Supermercado crear(@RequestBody Supermercado supermercado) {
        return supermercadoService.crear(supermercado);
    }

    @PutMapping("/{id}")
    public Supermercado actualizar(@PathVariable Long id, @RequestBody Supermercado supermercado) {
        return supermercadoService.actualizar(id, supermercado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        supermercadoService.eliminar(id);
    }

    @GetMapping("/exportar")
    public ResponseEntity<InputStreamResource> exportarExcel() {
        ByteArrayInputStream excel = supermercadoService.exportarExcel();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=supermercados.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(excel));
    }
}
