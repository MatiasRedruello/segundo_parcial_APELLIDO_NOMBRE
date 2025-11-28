package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LecturaEscritura {

    private String path;
    private ArrayList<String> datos;

    public LecturaEscritura(String path) {
        this.path = path;
    }

    //Lectura tiene una adaptacion para el ejercicio.Original esta en PruebaEscrituraLectura
    public void escritura(StringBuilder texto) {
        File arch = new File(this.path);
        BufferedWriter bw = null;

        try {
            FileWriter fw = new FileWriter(arch, true);//que
            bw = new BufferedWriter(fw);//como
            bw.write(texto.toString());
            bw.newLine();
            
        } catch (IOException ex) {
            System.out.println(ex.toString());
        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
            } catch (IOException ex) {
                System.out.println("Error al cerrar");;
            }
        }

    }

    //Lectura tiene una adaptacion para el ejercicio.Original esta en PruebaEscrituraLectura
    public ArrayList<?> lectura() {
        File arch = new File(this.path);
        BufferedReader br = null;
        datos = new ArrayList<>();
        try {
            FileReader fr = new FileReader(arch);
            br = new BufferedReader(fr);
            String linea;
            while ((linea = br.readLine()) != null) {
                datos.add(linea);
            }
        } catch (FileNotFoundException ex) {
            System.out.println(ex.toString());
        } catch (IOException ex) {
            System.out.println(ex.toString());
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar");

            }
        }
        return datos;
    }

    public void limpiarArch() {
        File arch = new File(this.path);
        BufferedWriter br = null;

        
        try {
            FileWriter fw = new FileWriter(arch);
            br = new BufferedWriter(fw);
            
            
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(LecturaEscritura.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LecturaEscritura.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

}
