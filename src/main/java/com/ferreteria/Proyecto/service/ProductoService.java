package com.ferreteria.Proyecto.service;


import com.ferreteria.Proyecto.model.Producto;
import com.ferreteria.Proyecto.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService {

    private final ProductoRepository productRepository;

    public ProductoService(ProductoRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Producto> traerProducto() {
        return productRepository.findAll();
    }

    @Override
    public Producto buscarProducto(Long codigoProducto) {
        return productRepository.findById(codigoProducto).orElse(null);
    }

    @Override
    public Producto crearProducto(Producto producto) {
        if(producto == null){
            return null;
        }
        // el id se genera automaticamente, con esto lo devolvemos junto con el producto creado
        return productRepository.save(producto);

    }

    @Override
    public Producto editarProducto(Long codigoProducto, Producto producto) {
        //buscar si el producto existe
        Producto productoExistente = buscarProducto(codigoProducto);
        if(productoExistente == null){
            return null;
        }
        //validar si cada uno de los elementos es null o no
        boolean valido = this.validarDatos(producto);
        if(valido == false){
            return null;
        }

        //actualizamos los datos con el producto
        productoExistente.setCategoria(producto.getCategoria());
        productoExistente.setDescripcion(producto.getDescripcion());
        productoExistente.setMarca(producto.getMarca());
        productoExistente.setNombre(producto.getNombre());
        productoExistente.setPrecio(producto.getPrecio());
        productoExistente.setStock(producto.getStock());

        return productRepository.save(productoExistente);
    }

    @Override
    public boolean eliminarProducto(Long codigoProducto) {
        Producto productoExistente = buscarProducto(codigoProducto);
        if(productoExistente == null){
            return false;
        }
        productRepository.delete(productoExistente);
        return true;
    }

    public boolean validarDatos(Producto producto){
        if(producto.getNombre()== null || producto.getNombre().isBlank()){
            return false;
        }
        if(producto.getMarca()== null || producto.getMarca().isBlank()){
            return false;
        }
        if(producto.getCategoria()== null || producto.getCategoria().isBlank()){
            return false;
        }

        if(producto.getPrecio() == null || producto.getPrecio() <= 0){
            return false;
        }
        if(producto.getStock()<=0){
            return false;
        }
        if(producto.getDescripcion()== null || producto.getDescripcion().isBlank()){
            return false;
        }
        return true;

    }
}
