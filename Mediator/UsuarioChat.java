/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mediator;

/**
 *
 * @author Agustin
 */
public class UsuarioChat extends Usuario {

    public UsuarioChat(ChatMediator mediador, String nombre) {
        super(mediador, nombre);
    }

    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println(">> " + this.nombre + " está enviando: " + mensaje);
        mediador.enviarMensaje(mensaje, this);
    }

    @Override
    public void recibirMensaje(String mensaje) {
        System.out.println(this.nombre + " ha recibido: [" + mensaje + "]");
    }
}