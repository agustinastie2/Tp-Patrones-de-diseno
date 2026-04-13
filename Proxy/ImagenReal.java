/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proxy;

/**
 *
 * @author Agustin
 */
class ImagenReal implements Imagen {
    private String nombreArchivo;

    public ImagenReal(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
        cargarDelDisco(nombreArchivo);
    }

    private void cargarDelDisco(String nombreArchivo) {
        System.out.println("Cargando imagen pesada del disco: " + nombreArchivo);
        // Simulación de una carga lenta
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
    }

    @Override
    public void mostrar() {
        System.out.println("Mostrando imagen: " + nombreArchivo);
    }
}
