/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package capllonch_massanet_francesc_sig_ud03;
import java.util.EventListener;

/**
 *
 * @author fran
 */
public interface AlarmaListener extends EventListener{
    public void alarmaActivada(AlarmaEvent alarma);
}
