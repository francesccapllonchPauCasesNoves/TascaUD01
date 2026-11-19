/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capllonch_massanet_francesc_sig_ud03;
import java.awt.Component;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.plaf.ComponentUI;
import javax.swing.Timer;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 *
 * @author fran
 */
public class RellotgeDigital extends JLabel{
    
    private boolean format24 = true;
    private boolean alarmaActivada = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String missatge = "Alarma!";
    
    private Timer timer;
    private List<AlarmaListener> listeners = new CopyOnWriteArrayList<>();
    
    public RellotgeDigital() {
        actualitzarRellotge();
        timer = new Timer(1000, e ->{
            actualitzarRellotge();
            comprovarAlarma();
        });
        timer.start();
    }
    
    private void actualitzarRellotge(){
        LocalTime horaActual = LocalTime.now();
        DateTimeFormatter format;
        
        if(format24){
            format = DateTimeFormatter.ofPattern("HH:mm:ss");
        }else{
            format= DateTimeFormatter.ofPattern("hh:mm:ss a");
        }
        
        setText(horaActual.format(format));
    }
    
    private void comprovarAlarma(){
        if(alarmaActivada){
            LocalTime horaActual = LocalTime.now();
            if(horaActual.getHour() == horaAlarma && horaActual.getMinute() == minutAlarma && horaActual.getSecond() == 0){
                mostrarAlarma();
            }
        }
    }
    
    public void addAlarmaListener(AlarmaListener listener) {
        listeners.add(listener);
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        listeners.remove(listener);
    }
    
    private void mostrarAlarma(){
        AlarmaEvent event = new AlarmaEvent(this, missatge);
        for(AlarmaListener listener : listeners){
            listener.alarmaActivada(event);
        }
    }

    public boolean isFormatHores() {
        return format24;
    }

    public void setFormatHores(boolean formatHores) {
        this.format24 = formatHores;
        actualitzarRellotge();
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
        if(horaAlarma > 0 && horaAlarma < 23){
            this.horaAlarma = horaAlarma;
        }
        
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if(horaAlarma > 0 && horaAlarma < 59){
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
