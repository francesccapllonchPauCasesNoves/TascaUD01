/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capllonch_massanet_francesc_sig_ud03;
import java.awt.Component;
import java.time.LocalTime;
import javax.accessibility.AccessibleContext;
import javax.swing.JLabel;
import javax.swing.event.EventListenerList;
import javax.swing.plaf.ComponentUI;
import javax.swing.Timer;

/**
 *
 * @author fran
 */
public class RellotgeDigital extends JLabel{
    
    private boolean format24 = true;
    private boolean alarmaActivada = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String missatge = "Rellotge digital creat!";

    public RellotgeDigital() {
        this.missatge = "Rellotge digital creat!";
    }
    
    private void actualitzarRellotge(){
        getHoraAlarma();
        getMinutAlarma();
        LocalTime.now();
    }

    public boolean isFormatHores() {
        return format24;
    }

    public void setFormatHores(boolean formatHores) {
        this.format24 = formatHores;
    }

    public boolean isAlarmaActivada() {
        return alarmaActivada;
    }

    public void setAlarmaActivada(boolean alarmaActivada) {
        this.alarmaActivada = alarmaActivada;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if(horaAlarma > 0 || horaAlarma < 59){
            this.horaAlarma = horaAlarma;
        }
        
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if(horaAlarma > 0 || horaAlarma < 59){
            this.minutAlarma = minutAlarma;
        }
    }

    public String getMissatge() {
        return missatge;
    }

    public void setMissatge(String missatge) {
        this.missatge = missatge;
    }


    
    
    
}
