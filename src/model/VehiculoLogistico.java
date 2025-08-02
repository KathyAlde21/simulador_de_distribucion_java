package model;

/**
 * Clase abstracta que representa un vehículo logístico genérico.
 * Principio SRP: Encapsula atributos y comportamientos básicos de un vehículo.
 */
public abstract class VehiculoLogistico {
	private String idVehiculo;
    private double capacidadCargaKg;
    private String ubicacionActual;
    private double velocidadPromedioKmH;

    public VehiculoLogistico(
    		String idVehiculo,
    		double capacidadCargaKg,
    		String ubicacionActual,
    		double velocidadPromedioKmH
    		) {
        this.idVehiculo = idVehiculo;
        this.capacidadCargaKg = capacidadCargaKg;
        this.ubicacionActual = ubicacionActual;
        this.velocidadPromedioKmH = velocidadPromedioKmH;
    }
    
    /* ---------------------------------------------------------------- */
    //Getter y Setter
	/**
	 * @return the idVehiculo
	 */
	public String getIdVehiculo() {
		return idVehiculo;
	}

	/**
	 * @param idVehiculo the idVehiculo to set
	 */
	public void setIdVehiculo(String idVehiculo) {
		this.idVehiculo = idVehiculo;
	}

	/**
	 * @return the capacidadCargaKg
	 */
	public double getCapacidadCargaKg() {
		return capacidadCargaKg;
	}

	/**
	 * @param capacidadCargaKg the capacidadCargaKg to set
	 */
	public void setCapacidadCargaKg(double capacidadCargaKg) {
		this.capacidadCargaKg = capacidadCargaKg;
	}

	/**
	 * @return the ubicacionActual
	 */
	public String getUbicacionActual() {
		return ubicacionActual;
	}

	/**
	 * @param ubicacionActual the ubicacionActual to set
	 */
	public void setUbicacionActual(String ubicacionActual) {
		this.ubicacionActual = ubicacionActual;
	}

	/**
	 * @return the velocidadPromedioKmH
	 */
	public double getVelocidadPromedioKmH() {
		return velocidadPromedioKmH;
	}

	/**
	 * @param velocidadPromedioKmH the velocidadPromedioKmH to set
	 */
	public void setVelocidadPromedioKmH(double velocidadPromedioKmH) {
		this.velocidadPromedioKmH = velocidadPromedioKmH;
	}

	/* ---------------------------------------------------------------- */
	/**
     * Desplaza el vehículo hasta el destino indicado.
     * @param destino Destino al que se desplaza el vehículo.
     */
    public abstract void desplazar(String destino);

    /**
     * Verifica el estado operativo del vehículo.
     */
    public abstract void verificarEstado();
    
}
