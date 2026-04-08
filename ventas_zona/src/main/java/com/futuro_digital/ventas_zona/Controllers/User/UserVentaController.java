package com.futuro_digital.ventas_zona.Controllers.User;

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
@RequestMapping(path = "/api/v2/venta")
public class UserVentaController {

    private final VentaService ventaService;

    @GetMapping("/all")
    public ResponseEntity<List<VentaResponse>> all(@AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v2/venta/all");
        log.info("Usuario: "+user.getUsername());
        return ResponseEntity.ok(ventaService.ventasListaUsuario(user));
    }

    @GetMapping("/all/inactive")
    public ResponseEntity<List<VentaResponse>> inactives(@AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v2/venta/all/inactive");
        log.info("Usuario: "+user.getUsername());
        return ResponseEntity.ok(ventaService.ventasInactivasUsuario(user));
    }

    @GetMapping("/find/{idVenta}")
    public ResponseEntity<VentaResponse> find(@PathVariable Long idVenta, @AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v2/venta/find/"+idVenta);
        log.info("Usuario: "+user.getUsername());
        return ResponseEntity.ok(ventaService.buscarVentaUsuario(idVenta, user));
    }

    @PostMapping("/save")
    public ResponseEntity<VentaResponse> save(@RequestBody @Valid VentaRequest request, @AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v2/venta/save");
        log.info("Usuario: "+user.getUsername());
        return ResponseEntity.ok(ventaService.crearVenta(request, user));
    }

    @PutMapping("/activate/{idVenta}")
    public ResponseEntity<String> activate(@PathVariable Long idVenta, @AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v2/venta/activate/"+idVenta);
        log.info("Usuario: "+user.getUsername());
        ventaService.activarVentaUsuario(idVenta, user);
        return ResponseEntity.ok("Venta activada correctamente!");
    }

    @DeleteMapping("/delete/{idVenta}")
    public ResponseEntity<String> delete(@PathVariable Long idVenta, @AuthenticationPrincipal User user){
        log.info("Endpoint Ejecutado: /api/v2/venta/delete/"+idVenta);
        log.info("Usuario: "+user.getUsername());
        ventaService.eliminarVentaUsuario(idVenta, user);
        return ResponseEntity.ok("Venta eliminada correctamente!");
    }

}
