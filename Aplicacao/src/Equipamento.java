public abstract class Equipamento {
	private final String codigoPatrimonio;
	private final String nome;
	private final String marca;
	private final String modelo;
	protected String situacao;
	
	public Equipamento(String codigoPatrimonio, String nome, String marca, String modelo) throws DadosInvalidos {
		if (codigoPatrimonio == null || codigoPatrimonio.trim().isEmpty()) {			
			throw new DadosInvalidos("O código do equipamento não deve ser composto somente de espaços em branco e nem ser vazio");
		}
		
		if (nome == null || nome.trim().isEmpty()) {
			throw new DadosInvalidos("O nome do equipamento não deve ser composto somente de espaços em branco e nem ser vazio");
		}
		
		if (marca == null || marca.trim().isEmpty()) {
			throw new DadosInvalidos("A marca do equipamento não deve ser composta somente de espaços em branco e nem ser vazia");
		}
		
		if (modelo == null || modelo.trim().isEmpty()) {
			throw new DadosInvalidos("o modelo do equipamento não deve ser composto somente de espaços em branco e nem ser vazio");
		}
		
		this.codigoPatrimonio = codigoPatrimonio;
		this.nome = nome;
		this.marca = marca;
		this.modelo = modelo;
		situacao = "Disponível";
	}

	public String getCodigoPatrimonio() {
		return codigoPatrimonio;
	}

	public String getNome() {
		return nome;
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	public String getSituacao() {
		return situacao;
	}
	
	public abstract boolean analiseCondicaoEmprestimo();
	public abstract int consultarPrazoEmprestimo();
	
	protected void retiradaEmprestimo() {
		situacao = "Emprestado";
	}
	
	protected void retiradaManutencao() {
		situacao = "em Manutenção";
	}
	
	protected void devolucao() {
		situacao = "Disponível";
	}
	
	protected void encerramentoManutencao() {
		situacao = "Disponível";
	}
}
