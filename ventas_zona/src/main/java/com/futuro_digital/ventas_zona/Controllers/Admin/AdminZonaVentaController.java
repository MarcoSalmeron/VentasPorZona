package com.futuro_digital.ventas_zona.Controllers.Admin;

import com.futuro_digital.ventas_zona.DTOs.Requests.ZonaVentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.ZonaVentaResponse;
import com.futuro_digital.ventas_zona.Services.ZonaVentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/zona")
public class AdminZonaVentaController {

    private final ZonaVentaService zonaVentaService;

    @GetMapping("/all")
    public ResponseEntity<List<ZonaVentaResponse>> all(){
        log.info("Endpoint Ejecutado: /api/v1/zona/all");
        return ResponseEntity.ok(zonaVentaService.zonaVentaLista());
    }

    @GetMapping("/all/inactive")
    public ResponseEntity<List<ZonaVentaResponse>> allInactive(){
        log.info("Endpoint Ejecutado: /api/v1/zona/all/inactive");
        return ResponseEntity.ok(zonaVentaService.zonaVentasInactivas());
    }

    @GetMapping("/find/{idZona}")
    public ResponseEntity<ZonaVentaResponse> allInactive(@PathVariable Long idZona){
        log.info("Endpoint Ejecutado: /api/v1/zona/find/"+idZona);
        return ResponseEntity.ok(zonaVentaService.buscarZonaVenta(idZona));
    }

    @PostMapping("/save")
    public ResponseEntity<ZonaVentaResponse> save(@RequestBody @Valid ZonaVentaRequest request){
        log.info("Endpoint Ejecutado: /api/v1/zona/save");
        return ResponseEntity.ok(zonaVentaService.crearZonaVenta(request));
    }

    @PutMapping("/update/{idZona}")
    public ResponseEntity<ZonaVentaResponse> update(@RequestBody @Valid ZonaVentaRequest request, @PathVariable Long idZona){
        log.info("Endpoint Ejecutado: /api/v1/zona/update/"+idZona);
        return ResponseEntity.ok(zonaVentaService.actualizarZonaVenta(request,idZona));
    }

    @PutMapping("/activate/{idZonaVenta}")
    public ResponseEntity<String> activate(@PathVariable Long idZonaVenta){
        log.info("Endpoint Ejecutado: /api/v1/zona/activate/"+idZonaVenta);
        zonaVentaService.activarZonaVenta(idZonaVenta);
        return ResponseEntity.ok("Zona de Ventas activada correctamente!");
    }

    @DeleteMapping("/delete/{idZona}")
    public ResponseEntity<String> delete(@PathVariable Long idZona){
        log.info("Endpoint Ejecutado: /api/v1/zona/delete/"+idZona);
        zonaVentaService.eliminarZonaVenta(idZona);
        return ResponseEntity.ok("Zona de Ventas eliminada correctamente!");
    }































}
