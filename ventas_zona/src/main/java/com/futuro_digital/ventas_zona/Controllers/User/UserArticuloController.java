package com.futuro_digital.ventas_zona.Controllers.User;

import com.futuro_digital.ventas_zona.DTOs.Response.ArticuloResponse;
import com.futuro_digital.ventas_zona.Services.ArticuloService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v2/articulo")
public class UserArticuloController {

    private final ArticuloService articuloService;

    @GetMapping("/all")
    public ResponseEntity<List<ArticuloResponse>> all(){
        log.info("Endpoint ejecutado: /api/v2/articulo/all");
        return ResponseEntity.ok(articuloService.articulosLista());
    }

    @GetMapping("/find/{idArticulo}")
    public ResponseEntity<ArticuloResponse> find(@PathVariable Long idArticulo){
        log.info("Endpoint ejecutado: /api/v2/articulo/find/"+idArticulo);
        return ResponseEntity.ok(articuloService.buscarArticulo(idArticulo));
    }
}
