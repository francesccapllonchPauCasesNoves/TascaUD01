/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capllonch_massanet_francesc_sig_ud03;
import java.util.EventObject;

/**
 *
 * @author fran
 */
public class AlarmaEvent extends EventObject{
    private String missatge = "Alarma!";
    
    public AlarmaEvent(Object source, String missatge) {
        super(source);
        this.missatge = missatge;
    }

    public String getMissatge() {
        return missatge;
    }
    
    
    
}
