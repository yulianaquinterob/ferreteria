package com.ferreteria.Proyecto.controller;


import com.ferreteria.Proyecto.model.Producto;
import com.ferreteria.Proyecto.service.IProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoWebController {

    private final IProductoService productService;

    public ProductoWebController(IProductoService productService) {

        this.productService = productService;
    }
//get para traer la lista de productos
    @GetMapping
    public String traerProductos(Model model){
        model.addAttribute(
                "productos",
                productService.traerProducto()
        );
        return "productos/lista";
    }
//get para traer la ágina del formulario
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute(
                "producto", new Producto());
        model.addAttribute("titulo", "Registrar producto");
        return "productos/formulario";

    }

    //post para guardar el formulario
    @PostMapping("/crear")
    public String crearProducto(@ModelAttribute Producto producto, Model model){
        Producto resultado;
        if(producto.getCodigoProducto() == null){
            resultado = productService.crearProducto(producto);
        } else {
            resultado = productService.editarProducto(producto.getCodigoProducto(),producto );
        }
        if(resultado == null){
            model.addAttribute(
                    "producto", producto);
            model.addAttribute(
                    "titulo",
                    producto.getCodigoProducto()== null
                    ? "Registrar producto"
                            : "Editar producto"
            );
            model.addAttribute(
                    "error",
                    "revisa los datos. Nombre, marca y categoria son obligatorios" +
                            "El precio debe ser mayor a cero y el stock no puede ser negativo"
            );

            return "productos/formulario";

        }
        return "redirect / productos";
    }

    @GetMapping("/editar/{codigoProducto}")
    public String mostrarFormularioEditar(
            @PathVariable Long codigoProducto,
            Model model) {

        Producto producto = productService.buscarProducto(codigoProducto);

        if (producto == null) {
            return "redirect:/productos";
        }

        model.addAttribute("producto", producto);
        model.addAttribute("titulo", "Editar producto");

        return "productos/formulario";
    }

    @PostMapping("/eliminar/{codigoProducto}")
    public String eliminarproducto(@PathVariable Long codigoProducto) {

        productService.eliminarProducto(codigoProducto);

        return "redirect:/productos";
    }

}
