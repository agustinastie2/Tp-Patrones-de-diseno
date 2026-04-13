/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Builder;

/**
 *
 * @author Agustin
 */
class Computadora {
    // requeridos
    private String procesador;
    private String memoriaRAM;
    // opcionales
    private String discoDuro;
    private String tarjetaGrafica;
    private boolean tieneBluetooth;

    private Computadora(ComputadoraBuilder builder) {
        this.procesador = builder.procesador;
        this.memoriaRAM = builder.memoriaRAM;
        this.discoDuro = builder.discoDuro;
        this.tarjetaGrafica = builder.tarjetaGrafica;
        this.tieneBluetooth = builder.tieneBluetooth;
    }

    @Override
    public String toString() {
        return "CPU: " + procesador + ", RAM: " + memoriaRAM + ", Almacenamiento: " + discoDuro + 
               ", GPU: " + tarjetaGrafica + ", Bluetooth: " + tieneBluetooth;
    }

    // Clase Builder
    public static class ComputadoraBuilder {
        private String procesador;
        private String memoriaRAM;
        private String discoDuro = "256GB HDD"; 
        private String tarjetaGrafica = "Integrada";
        private boolean tieneBluetooth = false;

        public ComputadoraBuilder(String procesador, String memoriaRAM) {
            this.procesador = procesador;
            this.memoriaRAM = memoriaRAM;
        }

        public ComputadoraBuilder setDiscoDuro(String discoDuro) {
            this.discoDuro = discoDuro;
            return this;
        }

        public ComputadoraBuilder setTarjetaGrafica(String tarjetaGrafica) {
            this.tarjetaGrafica = tarjetaGrafica;
            return this;
        }

        public ComputadoraBuilder setBluetooth(boolean tieneBluetooth) {
            this.tieneBluetooth = tieneBluetooth;
            return this;
        }

        public Computadora build() {
            return new Computadora(this);
        }
    }
}
