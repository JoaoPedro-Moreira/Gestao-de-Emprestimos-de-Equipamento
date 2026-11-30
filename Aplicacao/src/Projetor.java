public class Projetor extends Equipamento{
	/* Boolean é diferente de boolean. o Boolean é uma classe
	   Classe Boolean deixar comparações com null*/
	
	private Boolean hdmiDisponivel;
	private static int prazoEmprestimo = 2;
	
	public Projetor(String codigoPatrimonio, String nome, String marca, String modelo, Boolean hdmiDisponivel) throws DadosInvalidos {
		super(codigoPatrimonio, nome, marca, modelo); // Chama o super para passar os dados obrigatórios
		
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
		// É um ternário, um if else simplificado
		// hdmiDisponivel é true ? Se sim, retorna true, senão, é retorna falase
		return hdmiDisponivel ? true : false;
	}

	@Override
	public int consultarPrazoEmprestimo() {
		return prazoEmprestimo;
	}
		
}
