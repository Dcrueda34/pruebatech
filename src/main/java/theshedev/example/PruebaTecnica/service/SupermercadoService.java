package theshedev.example.PruebaTecnica.service;

import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import theshedev.example.PruebaTecnica.repository.SupermercadoRepository;
import theshedev.example.PruebaTecnica.entity.Supermercado;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.Optional;


@Service
public class SupermercadoService {

    @Autowired
    private SupermercadoRepository supermercadoRepository;

    public List<Supermercado> obtenerTodos() {
        return supermercadoRepository.findAll();
    }

    public Supermercado crear(Supermercado supermercado) {
        return supermercadoRepository.save(supermercado);
    }

    public Optional<Supermercado> obtenerPorId(Long id) {
        return supermercadoRepository.findById(id);
    }

    public Supermercado actualizar(Long id, Supermercado nuevosDatos) {
        Supermercado existente = supermercadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supermercado no encontrado"));

        existente.setNombre(nuevosDatos.getNombre());
        existente.setLogo(nuevosDatos.getLogo());

        return supermercadoRepository.save(existente);
    }


    public void eliminar(Long id) {
        supermercadoRepository.deleteById(id);
    }


    public ByteArrayInputStream exportarExcel() {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet hoja = workbook.createSheet("Supermercados");

            // Encabezado
            Row header = hoja.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Nombre");
            header.createCell(2).setCellValue("Logo");

            CreationHelper helper = workbook.getCreationHelper();
            Drawing<?> drawing = hoja.createDrawingPatriarch();

            int fila = 1;
            for (Supermercado s : supermercadoRepository.findAll()) {
                Row row = hoja.createRow(fila);
                row.createCell(0).setCellValue(s.getId());
                row.createCell(1).setCellValue(s.getNombre());

                try {
                    // Descarga la imagen del logo desde la URL
                    URL url = new URL(s.getLogo());
                    InputStream inputStream = url.openStream();
                    byte[] bytes = inputStream.readAllBytes();
                    int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
                    inputStream.close();

                    // Posición y creación de imagen
                    ClientAnchor anchor = helper.createClientAnchor();
                    anchor.setCol1(2); // Columna del logo
                    anchor.setRow1(fila); // Fila actual

                    Picture picture = drawing.createPicture(anchor, pictureIdx);
                    picture.resize(); // Ajusta tamaño a la celda

                    hoja.setColumnWidth(2, 20 * 256); // Ancho para la columna
                    row.setHeightInPoints(60);        // Alto para la fila

                } catch (IOException e) {
                    row.createCell(2).setCellValue("Logo no disponible");
                }

                fila++;
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());

        } catch (IOException e) {
            throw new RuntimeException("Error al exportar a Excel: " + e.getMessage());
        }
    }
}
