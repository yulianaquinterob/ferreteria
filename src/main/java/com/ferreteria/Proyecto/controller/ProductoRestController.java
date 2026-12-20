package com.ferreteria.Proyecto.controller;

import com.ferreteria.Proyecto.model.Producto;
import com.ferreteria.Proyecto.service.IProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoRestController {

    private final IProductoService productService;

    public ProductoRestController(IProductoService productService) {
        this.productService = productService;
    }


    @GetMapping
    public List<Producto> traerProducto(){
        return productService.traerProducto();
    }

    @GetMapping("/{codigoProducto}")
    public ResponseEntity<?> buscarProducto(@PathVariable Long codigoProducto){
        Producto producto = productService.buscarProducto(codigoProducto);

        if(producto == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encuentra un producto con código: "+ codigoProducto);
        }
        return ResponseEntity.ok(producto);
    }

    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Producto producto){
        Producto productoCreado = productService.crearProducto(producto);

        if(productoCreado == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Los datos del producto no son válidos");

        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoCreado);

    }

    @PutMapping("/{codigoProducto}")
    public ResponseEntity<?> editarProducto(@PathVariable Long codigoProducto ,
                                            @RequestBody Producto producto){
        Producto productoEditado = productService.editarProducto(codigoProducto, producto);
        if (producto == null){
            return ResponseEntity.badRequest()
                    .body("No fue posible editar el producto");

        }
        return ResponseEntity.ok(productoEditado);
    }

    @DeleteMapping("/{codigoProducto}")
    public ResponseEntity<String> eliminarProducto (@PathVariable Long codigoProducto){
        boolean productoEliminado = productService.eliminarProducto(codigoProducto);

        if(productoEliminado == false){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontro un producto con el  código: "+ codigoProducto);

        }
        return ResponseEntity.ok("Producto eliminado correctamente");
    }

}
