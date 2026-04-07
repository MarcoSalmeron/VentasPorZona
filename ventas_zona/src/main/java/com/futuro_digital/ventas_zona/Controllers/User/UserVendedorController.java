package com.futuro_digital.ventas_zona.Controllers.User;

import com.futuro_digital.ventas_zona.DTOs.Response.VendedorResponse;
import com.futuro_digital.ventas_zona.Services.VendedorService;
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
@RequestMapping(path = "/api/v2/vendedor")
public class UserVendedorController {

    private final VendedorService vendedorService;

    @GetMapping("/all")
    public ResponseEntity<List<VendedorResponse>> all(){
        log.info("Endpoint ejecutado: /api/v1/vendedor/all");
        return ResponseEntity.ok(vendedorService.vendedoresLista());
    }

    @GetMapping("/find/{idVendedor}")
    public ResponseEntity<VendedorResponse> find(@PathVariable Long idVendedor){
        log.info("Endpoint ejecutado: /api/v1/vendedor/find/"+idVendedor);
        return ResponseEntity.ok(vendedorService.buscarVendedor(idVendedor));
    }
}
