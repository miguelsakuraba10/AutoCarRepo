public class ClasseCaminhoes extends ClasseAutomotores {
	
	public ClasseCaminhoes(String corPar, String marcaPar, String modeloPar, String tipoPar) {
		super(corPar, marcaPar, modeloPar, tipoPar);
	}
	
	String cargaSuportadaAt;
	
	public String getCargaSuportada() {
		return cargaSuportadaAt;
	}
	
	public void setCargaSuportada (String corAt) {
		this.cargaSuportadaAt = cargaSuportadaAt;
	}
}
