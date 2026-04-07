package com.futuro_digital.ventas_zona.Controllers.Admin;

import com.futuro_digital.ventas_zona.DTOs.Requests.ArticuloRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.ArticuloResponse;
import com.futuro_digital.ventas_zona.Services.ArticuloService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/articulo")
public class AdminArticuloController {

    private final ArticuloService articuloService;

    @GetMapping("/all")
    public ResponseEntity<List<ArticuloResponse>> all(){
        log.info("Endpoint Ejecutado: /api/v1/articulo/all");
        return ResponseEntity.ok(articuloService.articulosLista());
    }

    @GetMapping("/all/inactive")
    public ResponseEntity<List<ArticuloResponse>> inactives(){
        log.info("Endpoint Ejecutado: /api/v1/articulo/all/inactives");
        return ResponseEntity.ok(articuloService.articulosInactivos());
    }

    @GetMapping("/find/{idArticulo}")
    public ResponseEntity<ArticuloResponse> find(@PathVariable Long idArticulo){
        log.info("Endpoint Ejecutado: /api/v1/articulo/find/"+idArticulo);
        return ResponseEntity.ok(articuloService.buscarArticulo(idArticulo));
    }

    @PostMapping("/save")
    public ResponseEntity<ArticuloResponse> save(@RequestBody @Valid ArticuloRequest request){
        log.info("Endpoint Ejecutado: /api/v1/articulo/save");
        return ResponseEntity.ok(articuloService.crearArticulo(request));
    }

    @PutMapping("/update/{idArticulo}")
    public ResponseEntity<ArticuloResponse> update(@RequestBody @Valid ArticuloRequest request,@PathVariable Long idArticulo){
        log.info("Endpoint Ejecutado: /api/v1/articulo/update/"+idArticulo);
        return ResponseEntity.ok(articuloService.actualizarArticulo(request,idArticulo));
    }

    @PutMapping("/activate/{idArticulo}")
    public ResponseEntity<String> activate(@PathVariable Long idArticulo){
        log.info("Endpoint Ejecutado: /api/v1/articulo/activate/"+idArticulo);
        articuloService.activarArticulo(idArticulo);
        return ResponseEntity.ok("Articulo activado correctamente!");
    }

    @DeleteMapping("/delete/{idArticulo}")
    public ResponseEntity<String> delete(@PathVariable Long idArticulo){
        log.info("Endpoint Ejecutado: /api/v1/articulo/delete/"+idArticulo);
        articuloService.eliminarArticulo(idArticulo);
        return ResponseEntity.ok("Articulo eliminado correctamente!");
    }
}
