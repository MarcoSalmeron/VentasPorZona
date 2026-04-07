package com.futuro_digital.ventas_zona.Controllers.User;

import com.futuro_digital.ventas_zona.DTOs.Response.ZonaVentaResponse;
import com.futuro_digital.ventas_zona.Services.ZonaVentaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v2/zona")
public class UserZonaVentaController {

    private final ZonaVentaService zonaVentaService;

    @GetMapping("/all")
    public ResponseEntity<List<ZonaVentaResponse>> all(){
        log.info("Endpoint ejecutado: /api/v2/zona/all");
        return ResponseEntity.ok(zonaVentaService.zonaVentaLista());
    }

    @GetMapping("/find/{idZonaVenta}")
    public ResponseEntity<ZonaVentaResponse> find(@PathVariable Long idZonaVenta){
        log.info("Endpoint ejecutado: /api/v2/zona/find/"+idZonaVenta);
        return ResponseEntity.ok(zonaVentaService.buscarZonaVenta(idZonaVenta));
    }
}
