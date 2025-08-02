package model;

import interfaces.Energizable;
import interfaces.Operativo;

/**
 * Representa un dron repartidor.
 */
public class DronRepartidor extends VehiculoLogistico implements Energizable, Operativo {

	private double nivelBateria;

    public DronRepartidor(
    		String idVehiculo,
    		double capacidadCargaKg,
    		String ubicacionActual,
    		double velocidadPromedioKmH,
    		double nivelBateria
    		) {
        super(idVehiculo, capacidadCargaKg, ubicacionActual, velocidadPromedioKmH);
        this.nivelBateria = nivelBateria;
    }
    
    /* ---------------------------------------------------------------- */
    //Getter y Setter
	/**
	 * @return the nivelBateria
	 */
	public double getNivelBateria() {
		return nivelBateria;
	}

	/**
	 * @param nivelBateria the nivelBateria to set
	 */
	public void setNivelBateria(double nivelBateria) {
		this.nivelBateria = nivelBateria;
	}
    
	/* ---------------------------------------------------------------- */
	@Override
    public void desplazar(String destino) {
        System.out.println("Dron repartidor " + getIdVehiculo() + " volando de " + getUbicacionActual() + " a " + destino + ".");
        setUbicacionActual(destino);
        nivelBateria -= 10; // Simulación de consumo de batería
    }

    @Override
    public void verificarEstado() {
        System.out.println("Estado del dron " + getIdVehiculo() + ". Nivel de batería: " + nivelBateria + "%.");
    }
    
    @Override
    public void recargar() {
        nivelBateria = 100;
        System.out.println("Dron " + getIdVehiculo() + " recargado al 100%.");
    }

    @Override
    public void calcularDesgaste() {
        System.out.println("Calculando desgaste del dron " + getIdVehiculo() + ".");
    }

    @Override
    public void registrarEntrega() {
        System.out.println("Registrando entrega con dron " + getIdVehiculo() + ".");
    }
}
