package app;

//import interfaces.*;

import model.*;
import rutas.RutaEntrega;
import simulacion.SimuladorDistribucion;

public class Main {

	public static void main(String[] args) {
		
		// Crear flota
        VehiculoLogistico cam = new CamionRefrigerado("C001", 5000, "Base", 60, -5, 100);
        VehiculoLogistico dron = new DronRepartidor("D001", 5, "Base", 40, 100);
        VehiculoLogistico moto = new MotoElectrica("M001", 50, "Base", 50, 100);
        VehiculoLogistico bici = new BicicletaCarga("B001", 20, "Base", 15);

        // Crear rutas
        RutaEntrega ruta1 = new RutaEntrega("Base", "Zona A", 10.5, 2);
        RutaEntrega ruta2 = new RutaEntrega("Base", "Zona B", 5.0, 1);

        // Simulación
        SimuladorDistribucion sim = new SimuladorDistribucion();
        sim.asignarRuta(cam, ruta1);
        sim.asignarRuta(dron, ruta1);
        sim.asignarRuta(moto, ruta2);
        sim.asignarRuta(bici, ruta2);

        sim.simularEntrega(cam);
        sim.simularEntrega(dron);
        sim.simularEntrega(moto);
        sim.simularEntrega(bici);

        // Mostrar bitácora
        sim.generarBitacora();

	}
}
