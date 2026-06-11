package actividad7;

	
	public class audiolibro extends libro {
	    private int duracion;
	    private String narrador;
		
	
	    public audiolibro(String titulo, String autor, int ejemplares, int prestados,
                int duracion, String narrador) {

  super(titulo, autor, ejemplares, prestados);

  this.duracion = duracion;
  this.narrador = narrador;
}

	
		public audiolibro () {
			super();
		}

		public int getDuracion() {
			return duracion;
		}

		public void setDuracion(int duracion) {
			this.duracion = duracion;
		}

		public String getNarrador() {
			return narrador;
		}

		public void setNarrador(String narrador) {
			this.narrador = narrador;
		}

		@Override
		public String toString() {
			return super.toString()+ "audiolibro [duracion=" + duracion + ", narrador=" + narrador + "]";
		}
	    

		}
		

