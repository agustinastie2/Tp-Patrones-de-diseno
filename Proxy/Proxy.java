/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proxy;

/**
 *
 * @author Agustin
 */
public class Proxy {
    public static void main(String[] args) {
        Imagen imagen = new ProxyImagen("foto_vacaciones_1080p.jpg");

        // La imagen aún no se ha cargado en memoria
        System.out.println("El objeto proxy fue creado, pero la imagen real no se ha cargado.");

        // La imagen se carga del disco y luego se muestra
        imagen.mostrar(); 
        
        System.out.println("--- Segunda vez que se llama ---");
        // La imagen ya está en memoria, no se vuelve a cargar
        imagen.mostrar(); 
    }
}