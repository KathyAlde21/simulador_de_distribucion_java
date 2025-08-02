package simulacion;

import model.VehiculoLogistico;
import interfaces.Energizable;
import interfaces.CombustibleFosil;
import interfaces.Operativo;
import rutas.RutaEntrega;

import java.util.*;

/**
 * Simulador de distribución: asigna rutas, simula entregas y mantiene bitácora.
 */
public class SimuladorDistribucion {
	private Map<VehiculoLogistico, RutaEntrega> asignaciones = new HashMap<>();
    private Map<VehiculoLogistico, List<String>> bitacora = new HashMap<>();

    /* ---------------------------------------------------------------- */
    /**
     * Asigna una ruta de entrega a un vehículo.
     */
    public void asignarRuta(VehiculoLogistico vehiculo, RutaEntrega ruta) {
        asignaciones.put(vehiculo, ruta);
        bitacora.put(vehiculo, new ArrayList<>());
        bitacora.get(vehiculo).add("Ruta asignada: " + ruta);
    }

    /* ---------------------------------------------------------------- */
    /**
     * Simula una entrega completa: desplazamiento, registro, verificación y recarga/repostaje.
     */
    public void simularEntrega(VehiculoLogistico vehiculo) {
        RutaEntrega ruta = asignaciones.get(vehiculo);
        if (ruta == null) {
            System.out.println("No hay ruta asignada para el vehículo " + vehiculo.getIdVehiculo());
            return;
        }
        // Desplazamiento
        vehiculo.desplazar(ruta.getDestino());
        bitacora.get(vehiculo).add("Desplazado a " + ruta.getDestino());

        // Registro de entrega
        if (vehiculo instanceof Operativo) {
            ((Operativo) vehiculo).registrarEntrega();
            bitacora.get(vehiculo).add("Entrega registrada");
        }

        // Verificación de estado
        vehiculo.verificarEstado();
        bitacora.get(vehiculo).add("Estado verificado");

        // Recarga o repostaje
        if (vehiculo instanceof Energizable) {
            ((Energizable) vehiculo).recargar();
            bitacora.get(vehiculo).add("Recarga realizada");
        }
        if (vehiculo instanceof CombustibleFosil) {
            ((CombustibleFosil) vehiculo).repostar();
            bitacora.get(vehiculo).add("Repostaje realizado");
        }

        // Cálculo de desgaste
        if (vehiculo instanceof Operativo) {
            ((Operativo) vehiculo).calcularDesgaste();
            bitacora.get(vehiculo).add("Desgaste calculado");
        }
    }

    /* ---------------------------------------------------------------- */
    /**
     * Muestra la bitácora de operaciones de todos los vehículos.
     */
    public void generarBitacora() {
        for (Map.Entry<VehiculoLogistico, List<String>> entry : bitacora.entrySet()) {
            VehiculoLogistico vehiculo = entry.getKey();
            List<String> logs = entry.getValue();
            System.out.println("\nBitácora de vehículo " + vehiculo.getIdVehiculo() + ":");
            for (String log : logs) {
                System.out.println(" - " + log);
            }
        }
    }
	
}
