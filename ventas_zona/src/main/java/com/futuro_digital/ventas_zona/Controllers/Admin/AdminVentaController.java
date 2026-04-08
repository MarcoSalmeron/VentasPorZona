package com.futuro_digital.ventas_zona.Controllers.Admin;

import com.futuro_digital.ventas_zona.DTOs.Requests.VentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VentaResponse;
import com.futuro_digital.ventas_zona.Models.User;
import com.futuro_digital.ventas_zona.Services.VentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/venta")
public class AdminVentaController {

    private final VentaService ventaService;

    @GetMapping("/all")
    public ResponseEntity<List<VentaResponse>> all(){
        log.info("Endpoint Ejecutado: /api/v1/venta/all");
        return ResponseEntity.ok(ventaService.ventasLista());
    }

    @GetMapping("/all/inactive")
    public ResponseEntity<List<VentaResponse>> inactives(){
        log.info("Endpoint Ejecutado: /api/v1/venta/all/inactives");
        return ResponseEntity.ok(ventaService.ventasInactivas());
    }

    @GetMapping("/find/{idVenta}")
    public ResponseEntity<VentaResponse> find(@PathVariable Long idVenta){
        log.info("Endpoint Ejecutado: /api/v1/venta/find/"+idVenta);
        return ResponseEntity.ok(ventaService.buscarVenta(idVenta));
    }

    @PostMapping("/save")
    public ResponseEntity<VentaResponse> save(@RequestBody @Valid VentaRequest request, @AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v1/venta/save");
        log.info("Usuario: "+user.getUsername());
        return ResponseEntity.ok(ventaService.crearVenta(request, user));
    }

    @PutMapping("/activate/{idVenta}")
    public ResponseEntity<String> activate(@PathVariable Long idVenta){
        log.info("Endpoint Ejecutado: /api/v1/venta/activate/"+idVenta);
        ventaService.activarVenta(idVenta);
        return ResponseEntity.ok("Venta activada correctamente!");
    }

    @DeleteMapping("/delete/{idVenta}")
    public ResponseEntity<String> delete(@PathVariable Long idVenta){
        log.info("Endpoint Ejecutado: /api/v1/venta/delete/"+idVenta);
        ventaService.eliminarVenta(idVenta);
        return ResponseEntity.ok("Venta eliminada correctamente!");
    }
}
