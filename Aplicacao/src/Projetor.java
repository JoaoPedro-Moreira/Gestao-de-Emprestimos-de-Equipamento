public class Projetor extends Equipamento{
	private Boolean hdmiDisponivel; // Classe Boolean permite comparações com null
	private static int prazoEmprestimo = 2;
	
	public Projetor(String codigoPatrimonio, String nome, String marca, String modelo, Boolean hdmiDisponivel) throws DadosInvalidos {
		super(codigoPatrimonio, nome, marca, modelo);
		
		if (hdmiDisponivel == null)  {
			throw new DadosInvalidos("O cabo HDMI deve ter sua disponibilidade informada");
		}
						
		this.hdmiDisponivel = hdmiDisponivel;		
	}
	
	
	public Boolean getHdmiDisponivel() {
		return hdmiDisponivel;
	}


	public static int getPrazoEmprestimo() {
		return prazoEmprestimo;
	}


	public static void setPrazoEmprestimo(int prazo) throws DadosInvalidos{
		if (prazo <= 0) {
			throw new DadosInvalidos("O prazo de empréstimo deve ser positivo e maior do que 0");
		}
		prazoEmprestimo = prazo;
	}


	@Override
	public boolean analiseCondicaoEmprestimo() {
		return hdmiDisponivel ? true : false;
	}

	@Override
	public int consultarPrazoEmprestimo() {
		return prazoEmprestimo;
	}
		
}
