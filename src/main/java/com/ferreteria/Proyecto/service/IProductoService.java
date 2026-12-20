package com.ferreteria.Proyecto.service;


import com.ferreteria.Proyecto.model.Producto;

import java.util.List;

public interface IProductoService {
    List<Producto> traerProducto();
    Producto buscarProducto (Long codigoProducto);
    Producto crearProducto(Producto producto);
    Producto editarProducto(Long codigoProducto, Producto producto);
    boolean eliminarProducto(Long codigoProducto);
}
