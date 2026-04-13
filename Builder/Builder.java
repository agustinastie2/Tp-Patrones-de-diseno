/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Builder;

/**
 *
 * @author Agustin
 */
public class Builder {
    public static void main(String[] args) {
        // Construimos una computadora básica 
        Computadora pcOficina = new Computadora.ComputadoraBuilder("Intel Core i3", "8GB")
                .setDiscoDuro("512GB SSD")
                .build();

        // Construimos una computadora Gamer
        Computadora pcGamer = new Computadora.ComputadoraBuilder("AMD Ryzen 9", "32GB")
                .setDiscoDuro("2TB NVMe")
                .setTarjetaGrafica("RTX 4090")
                .setBluetooth(true)
                .build();

        System.out.println("PC Oficina: " + pcOficina);
        System.out.println("PC Gamer: " + pcGamer);
    }
}
