package model;

import interfaces.CombustibleFosil;
import interfaces.Operativo;

/**
 * Representa un camión refrigerado.
 */
public class CamionRefrigerado extends VehiculoLogistico implements Operativo, CombustibleFosil {

	private double temperaturaCarga;
    private double nivelCombustible;

    public CamionRefrigerado(
    		String idVehiculo,
    		double capacidadCargaKg,
    		String ubicacionActual,
    		double velocidadPromedioKmH,
            double temperaturaCarga,
            double nivelCombustible
            ) {
    		super(idVehiculo, capacidadCargaKg, ubicacionActual, velocidadPromedioKmH);
    		this.temperaturaCarga = temperaturaCarga;
    		this.nivelCombustible = nivelCombustible;
    }
    
    /* ---------------------------------------------------------------- */
    //Getter y Setter
	/**
	 * @return the temperaturaCarga
	 */
	public double getTemperaturaCarga() {
		return temperaturaCarga;
	}

	/**
	 * @param temperaturaCarga the temperaturaCarga to set
	 */
	public void setTemperaturaCarga(double temperaturaCarga) {
		this.temperaturaCarga = temperaturaCarga;
	}
	
	/**
	 * @return the nivelCombustible
	 */
	public double getNivelCombustible() {
		return nivelCombustible;
	}

	/**
	 * @param nivelCombustible the nivelCombustible to set
	 */
	public void setNivelCombustible(double nivelCombustible) {
		this.nivelCombustible = nivelCombustible;
	}

	/* ---------------------------------------------------------------- */
	@Override
    public void desplazar(String destino) {
        System.out.println("Camión refrigerado " + getIdVehiculo() + " desplazándose de " + getUbicacionActual() + " a " + destino + ".");
        setUbicacionActual(destino);
        nivelCombustible -= 20; // consumo simulado
    }

    @Override
    public void verificarEstado() {
        System.out.println("Verificando estado del camión refrigerado " + getIdVehiculo() + ". Temperatura: "
            + temperaturaCarga + "°C, Combustible: " + nivelCombustible + " litros.");
    }

    @Override
    public void repostar() {
        nivelCombustible = 100;
        System.out.println("Camión " + getIdVehiculo() + " repostado al nivel máximo.");
    }

    @Override
    public void calcularDesgaste() {
        System.out.println("Calculando desgaste del camión refrigerado " + getIdVehiculo() + ".");
    }

    @Override
    public void registrarEntrega() {
        System.out.println("Registrando entrega en camión refrigerado " + getIdVehiculo() + ".");
    }
}
