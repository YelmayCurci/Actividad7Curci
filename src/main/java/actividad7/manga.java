package actividad7;



public class manga extends libro{ //,materialDigital = Se esta aplicando la regla de herencia multiple pero el servidor dejava no permite esta regla
	    private int numeroTomo;
	    private String ilustrador;
	    
		
		public manga() {
		}

		public manga(String titulo, String autor, int ejemplares, int prestados,
	             int numeroTomo, String ilustrador) {

	    super(titulo, autor, ejemplares, prestados);

	    this.numeroTomo = numeroTomo;
	    this.ilustrador = ilustrador;
	}

		public int getNumeroTomo() {
			return numeroTomo;
		}

		public void setNumeroTomo(int numeroTomo) {
			this.numeroTomo = numeroTomo;
		}

		public String getIlustrador() {
			return ilustrador;
		}

		public void setIlustrador(String ilustrador) {
			this.ilustrador = ilustrador;
		}
	    


		@Override
		public String toString() {
			return super.toString()+ "\nmanga numeroTomo=" + numeroTomo + "\nilustrador=" + ilustrador + "";
		}



	}

