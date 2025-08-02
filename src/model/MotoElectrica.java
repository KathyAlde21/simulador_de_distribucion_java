package model;

import interfaces.Energizable;
import interfaces.Operativo;

/**
 * Representa una motocicleta eléctrica.
 */
public class MotoElectrica extends VehiculoLogistico implements Energizable, Operativo {
	private double nivelBateria;

    public MotoElectrica(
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
        System.out.println("Moto eléctrica " + getIdVehiculo() + " viajando de " + getUbicacionActual() + " a " + destino + ".");
        setUbicacionActual(destino);
        nivelBateria -= 5; // Simulación de consumo de batería
    }

    @Override
    public void verificarEstado() {
        System.out.println("Estado de la moto eléctrica " + getIdVehiculo() + ". Nivel de batería: " + nivelBateria + "%.");
    }
    
    @Override
    public void recargar() {
        nivelBateria = 100;
        System.out.println("Moto eléctrica " + getIdVehiculo() + " recargada al 100%.");
    }

    @Override
    public void calcularDesgaste() {
        System.out.println("Calculando desgaste de la moto eléctrica " + getIdVehiculo() + ".");
    }

    @Override
    public void registrarEntrega() {
        System.out.println("Registrando entrega con moto eléctrica " + getIdVehiculo() + ".");
    }
    
}
