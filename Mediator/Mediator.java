/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mediator;

/**
 *
 * @author Agustin
 */
public class Mediator {
    public static void main(String[] args) {
        ChatMediator mediador = new SalaChat();

        Usuario u1 = new UsuarioChat(mediador, "Ana");
        Usuario u2 = new UsuarioChat(mediador, "Carlos");
        Usuario u3 = new UsuarioChat(mediador, "Lucía");
        Usuario u4 = new UsuarioChat(mediador, "Pedro");

        mediador.agregarUsuario(u1);
        mediador.agregarUsuario(u2);
        mediador.agregarUsuario(u3);
        mediador.agregarUsuario(u4);

        u1.enviarMensaje("¡Hola a todos!");
    }
}
