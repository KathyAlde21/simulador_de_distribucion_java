package rutas;

/**
 * Representa una ruta de entrega.
 * Principio SRP: Encapsula datos de la ruta.
 */
public class RutaEntrega {
	 private String origen;
	    private String destino;
	    private double distanciaKm;
	    private int nivelDificultad;

	    public RutaEntrega(String origen, String destino, double distanciaKm, int nivelDificultad) {
	        this.origen = origen;
	        this.destino = destino;
	        this.distanciaKm = distanciaKm;
	        this.nivelDificultad = nivelDificultad;
	    }

	    /* ---------------------------------------------------------------- */
	    //Getter y Setter
		/**
		 * @return the origen
		 */
		public String getOrigen() {
			return origen;
		}

		/**
		 * @param origen the origen to set
		 */
		public void setOrigen(String origen) {
			this.origen = origen;
		}

		/**
		 * @return the destino
		 */
		public String getDestino() {
			return destino;
		}

		/**
		 * @param destino the destino to set
		 */
		public void setDestino(String destino) {
			this.destino = destino;
		}

		/**
		 * @return the distanciaKm
		 */
		public double getDistanciaKm() {
			return distanciaKm;
		}

		/**
		 * @param distanciaKm the distanciaKm to set
		 */
		public void setDistanciaKm(double distanciaKm) {
			this.distanciaKm = distanciaKm;
		}

		/**
		 * @return the nivelDificultad
		 */
		public int getNivelDificultad() {
			return nivelDificultad;
		}

		/**
		 * @param nivelDificultad the nivelDificultad to set
		 */
		public void setNivelDificultad(int nivelDificultad) {
			this.nivelDificultad = nivelDificultad;
		}
		
		/* ---------------------------------------------------------------- */
		@Override
		public String toString() {
		    return String.format("Ruta [Origen=%s, Destino=%s, Distancia=%.2fkm, Dificultad=%d]",
		    		origen, destino, distanciaKm, nivelDificultad);
		}
}
