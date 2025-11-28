
package modelo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Serializador {
    private ArrayList<?> lista;
    public   void guardarObjetoSerializable(ArrayList<? extends Serializable> n,String path){
        try {
            
            FileOutputStream fos = new FileOutputStream(path);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(n);
            
            
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Serializador.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Serializador.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    
    public  ArrayList<?> cargarObjetoSerializable(String path){  
        try {
            FileInputStream fis = new FileInputStream(path);
            
            ObjectInputStream ois = new ObjectInputStream(fis);
            
            this.lista = (ArrayList<?>)ois.readObject();
           
            return this.lista;
            
            
        } catch (FileNotFoundException ex) {
            System.out.println(ex.toString());
        } catch (IOException ex) {
            System.out.println(ex.toString());
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.toString());
        }
        return null;
    }
    

    
}
