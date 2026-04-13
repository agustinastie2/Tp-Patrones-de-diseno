/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mediator;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Agustin
 */
class SalaChat implements ChatMediator {
    private List<Usuario> usuarios;

    public SalaChat() {
        this.usuarios = new ArrayList<>();
    }

    @Override
    public void agregarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    @Override
    public void enviarMensaje(String mensaje, Usuario remitente) {
        for (Usuario u : usuarios) {
            // El mensaje no debe ser recibido por quien lo envía
            if (u != remitente) {
                u.recibirMensaje(remitente.nombre + " dice: " + mensaje);
            }
        }
    }
}
