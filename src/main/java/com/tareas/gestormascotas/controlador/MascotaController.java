package com.tareas.gestormascotas.controlador;

import com.tareas.gestormascotas.modelo.MascotaDAO;
import com.tareas.gestormascotas.modelo.Perro;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MascotaController {

    //Las etiquetas @FXML vinculan estas variables con los IDs de las vistas FXML
    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private TextField txtRaza;
    @FXML private Label lblMensaje;

    private final MascotaDAO mascotaDAO = new MascotaDAO();

    @FXML
    protected void guardarMascota(){
        //1. Obtener los datos de la vista
        String nombre = txtNombre.getText();
        int edad = Integer.parseInt(txtEdad.getText());
        String raza = txtRaza.getText();

        //2. Usar tu Modelo (Crear el objeto Perro)
        Perro nuevoPerro = new Perro(nombre,edad,raza);

        //3. Guardar en Base de Datos
        boolean exito = mascotaDAO.guardarPerro(nuevoPerro);

        //4. Actualizar la vista
        if(exito){
            lblMensaje.setText("Perro guardado con exito!");
            //Limpiar campos
            txtNombre.clear();
            txtEdad.clear();
            txtRaza.clear();
        }else{
            lblMensaje.setText("Error al guardar en la BD");
        }
    }


}
