package model;

import interfaces.Operativo;

/**
 * Representa una bicicleta de carga.
 */
public class BicicletaCarga extends VehiculoLogistico implements Operativo {

	public BicicletaCarga(
			String idVehiculo,
			double capacidadCargaKg,
			String ubicacionActual,
			double velocidadPromedioKmH
			) { 
        super(idVehiculo, capacidadCargaKg, ubicacionActual, velocidadPromedioKmH);
    }

	/* ---------------------------------------------------------------- */
    @Override
    public void desplazar(String destino) {
        System.out.println("Bicicleta de carga " + getIdVehiculo() + " pedaleando de " + getUbicacionActual() + " a " + destino + ".");
        setUbicacionActual(destino);
    }

    @Override
    public void verificarEstado() {
        System.out.println("Bicicleta de carga " + getIdVehiculo() + " en buen estado. Listo para entregas.");
    }
    
    @Override
    public void calcularDesgaste() {
        System.out.println("Calculando desgaste de la bicicleta de carga " + getIdVehiculo() + ".");
    }

    @Override
    public void registrarEntrega() {
        System.out.println("Registrando entrega con bicicleta de carga " + getIdVehiculo() + ".");
    }
}
