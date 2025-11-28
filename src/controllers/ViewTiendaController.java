/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.beans.binding.StringBinding;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.LecturaEscritura;
import modelo.Producto;
import modelo.Serializador;

public class ViewTiendaController implements Initializable {

    @FXML
    ListView<String> lstCarrito;
    @FXML
    TableView<Producto> tvProductos;
    @FXML
    TableColumn<Producto, String> colNombre;
    @FXML
    TableColumn<Producto, Double> colPrecio;
    @FXML
    TableColumn<Producto, Integer> colStock;
    @FXML
    TextField txtCantidad;
    @FXML
    Label lblProductos;
    @FXML
    Label lblCarrito;
    @FXML 
    Button btnConfirmarCompra;
    //Relacionado a la serializacion
    String pathClientes = "Productos.dat";
    Serializador s = new Serializador();
    ArrayList<Producto> p = new ArrayList<>();
    File f = new File(pathClientes);

    //Relacionado a la compra
    ArrayList<Double> listaPrecio = new ArrayList<>();
    ArrayList<String> listaProducto = new ArrayList<>();
    ArrayList<Integer> listaCantidad = new ArrayList<>();
    
    //Relacionado al ticket
    String pathTicket = "ticket.txt";
    LecturaEscritura le = new LecturaEscritura(pathTicket);
    
    double compra = 0;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        if (!f.exists()) {
            lblProductos.setText("ERROR AL CARGAR LA TABLA DE PRODUCTOS");
        } else {
            cargarSerializableProducto();
        }

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
    }

    @FXML
    private void agregar() {

        Producto p = tvProductos.getSelectionModel().getSelectedItem();
        int cantidad = Integer.parseInt(!txtCantidad.getText().isEmpty() ? txtCantidad.getText() : "-1");
        
        if (p != null && p.getStock() > 0 && p.getStock() > cantidad) {
            lblCarrito.setText("Carrito");
            lstCarrito.getItems().add(p.getNombre() + "--------------" + cantidad);
            this.listaCantidad.add(cantidad);
            this.listaPrecio.add(p.getPrecio());
            this.listaProducto.add(p.getNombre());
        } else {
            lblCarrito.setText("Error" + "\n" + "No selecciono un producto o stock insuficiente");
        }

    }

    @FXML
    private void confirmarCompra() {
        if (!lstCarrito.getItems().isEmpty()) {
           double totalCompra =  this.totalCompra();
           StringBuilder formatoTicket = this.formatoTicket(totalCompra);
           this.generarTicke(formatoTicket);
           btnConfirmarCompra.setVisible(false);
           this.actualizarStock();
        } else {
            lblCarrito.setText("ERROR" + "\n" + "Carrito vacio");
        }
    }

    private void cargarSerializableProducto() {

        p = (ArrayList<Producto>) s.cargarObjetoSerializable(pathClientes);
        for (Producto c : this.p) {
            tvProductos.getItems().add(c);

        }

    }

    private double totalCompra() {

        double total = 0.0;

        // Suponemos que ambas listas tienen el mismo tamaño
        for (int i = 0; i < this.listaPrecio.size(); i++) {
            total += this.listaPrecio.get(i) * this.listaCantidad.get(i);
        }

        return total;

    }
    private void generarTicke(StringBuilder sb){
        this.le.escritura(sb);
        System.out.println("Ticket generado");
    }
    
    private StringBuilder  formatoTicket(double totalCompra){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre Producto " +" - " + " Cantidad " + " - " + "SubTotal" + "\n");
        
        for (int i = 0; i < this.listaPrecio.size(); i++) {
            sb.append(lstCarrito.getItems().get(i) +"------------");
            sb.append(String.valueOf(this.listaPrecio.get(i) * this.listaCantidad.get(i) +"\n"));
            
        }
        sb.append("TOTAL A PAGAR: "+ String.valueOf(totalCompra));

        return sb;
    }
    
    private void actualizarStock(){
        p = (ArrayList<Producto>) s.cargarObjetoSerializable(pathClientes);
        int nuevoStock = 0;
        for (int i = 0; i < this.listaProducto.size(); i++) {
            if(p.get(i).getNombre().equals(this.listaProducto.get(i))){
                nuevoStock = p.get(i).getStock()-listaCantidad.get(i);
                p.get(i).setStock(nuevoStock);
            }
            s.guardarObjetoSerializable(p, pathClientes);
        }
    }
}
