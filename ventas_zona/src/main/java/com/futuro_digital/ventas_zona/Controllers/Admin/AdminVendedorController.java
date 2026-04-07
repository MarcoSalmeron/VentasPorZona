package com.futuro_digital.ventas_zona.Controllers.Admin;

import com.futuro_digital.ventas_zona.DTOs.Requests.VendedorRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VendedorResponse;
import com.futuro_digital.ventas_zona.Services.VendedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/vendedor")
public class AdminVendedorController {

    private final VendedorService vendedorService;

    @GetMapping("/all")
    public ResponseEntity<List<VendedorResponse>> all(){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/all");
        return ResponseEntity.ok(vendedorService.vendedoresLista());
    }

    @GetMapping("/all/inactive")
    public ResponseEntity<List<VendedorResponse>> inactives(){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/all/inactive");
        return ResponseEntity.ok(vendedorService.vendedoresInactivos());
    }

    @GetMapping("/find/{idVendedor}")
    public ResponseEntity<VendedorResponse> save(@PathVariable Long idVendedor){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/find/"+idVendedor);
        return ResponseEntity.ok(vendedorService.buscarVendedor(idVendedor));
    }

    @PostMapping("/save")
    public ResponseEntity<VendedorResponse> save(@RequestBody @Valid VendedorRequest request){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/save");
        return ResponseEntity.ok(vendedorService.crearVendedor(request));
    }

    @PutMapping("/update/{idVendedor}")
    public ResponseEntity<VendedorResponse> update(@RequestBody @Valid VendedorRequest request, @PathVariable Long idVendedor){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/update/"+idVendedor);
        return ResponseEntity.ok(vendedorService.actualizarVendedor(request, idVendedor));
    }

    @PutMapping("/activate/{idVendedor}")
    public ResponseEntity<String> activate(@PathVariable Long idVendedor){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/activate/"+idVendedor);
        vendedorService.activarVendedor(idVendedor);
        return ResponseEntity.ok("Vendedor activado correctamente!");
    }

    @DeleteMapping("/delete/{idVendedor}")
    public ResponseEntity<String> delete(@PathVariable Long idVendedor){
        log.info("Endpoint Ejecutado: /api/v1/vendedor/delete/"+idVendedor);
        vendedorService.eliminarVendedor(idVendedor);
        return ResponseEntity.ok("Vendedor eliminado correctamente!");
    }
}
