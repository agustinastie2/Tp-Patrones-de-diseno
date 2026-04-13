/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Mediator;

/**
 *
 * @author Agustin
 */
public interface ChatMediator {
    void enviarMensaje(String mensaje, Usuario remitente);
    void agregarUsuario(Usuario usuario);
}
