import java.time.LocalDate;

public class Emprestimo {
	private Usuario usuario; // Associação entre classe, trazendo uma referência direta de uma classe para outra
	private Equipamento equipamento;
	private LocalDate dataRetirada;
	private LocalDate dataPrevistaDevolucao;
	private LocalDate dataDevolucaoReal = null; // É null pq não há definição de dado nessa parte
	
	public Emprestimo(Usuario usuario, Equipamento equipamento, LocalDate dataRetirada) throws DadosInvalidos {
		if (usuario == null) {
			throw new DadosInvalidos("A vinculão de um usuário é obrigatória para criar um empréstimo");
		}
		
		// equalsIgnoreCase verifica o que há escrito sem considerar maiúsculas e minúsculas
		if (!usuario.getSituacao().equalsIgnoreCase("Ativa")) {
			throw new DadosInvalidos("Somente usuários com cadastro ativo estão liberados para efetuar o empréstimos");
		}
		
		if (equipamento == null) {
			throw new DadosInvalidos("O equipamento precisa ser informado corretamente para efetuar o empréstimo");
		}
		
		if (dataRetirada == null) {
			throw new DadosInvalidos("A data da retirada não pode ser nula para um empréstimo de equipamento");
		}
		
		this.usuario = usuario;
		this.equipamento = equipamento;
		this.dataRetirada = dataRetirada;
		dataPrevistaDevolucao = this.dataRetirada.plusDays(equipamento.consultarPrazoEmprestimo()); // PlusDays adiciona dias a uma LocalDate		
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public Equipamento getEquipamento() {
		return equipamento;
	}

	public LocalDate getDataRetirada() {
		return dataRetirada;
	}

	public LocalDate getDataPrevistaDevolucao() {
		return dataPrevistaDevolucao;
	}

	public LocalDate getDataDevolucaoReal() {
		return dataDevolucaoReal;
	}
	
	public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) throws DadosInvalidos {
		if (dataDevolucaoReal == null) {
			throw new DadosInvalidos("A data atualizada da devolução efetiva não pode ser nula");
		}
		
		this.dataDevolucaoReal = dataDevolucaoReal;
	}

	public void registrarDevolucao(LocalDate devolucaoEfetiva) throws DadosInvalidos {
		if (devolucaoEfetiva == null) {
			throw new DadosInvalidos("A data da devolução efetiva não pode ser nula");
		}
		
		// isBefore compara se a data passa por parâmetro é anterior à data salva anteriormente
		if (devolucaoEfetiva.isBefore(dataRetirada)) {
			throw new DadosInvalidos("O registro da devolução do equipamento somente é efetuado caso a data da devolução efetiva seja posterior ou igual à data de retirada");
		}
		
		dataDevolucaoReal = devolucaoEfetiva;
	}
	
	public int consultarAtraso() {		
		if (dataDevolucaoReal == null) {
			return 0;
		}
		
		int diasAtrasados = 0;
		LocalDate copiaData = dataPrevistaDevolucao; // Copia o dado para usar no loop e não modificar o original
		
		while (copiaData.isBefore(dataDevolucaoReal)) { // Execução repete enquanto a cópia não é igual a dataDevolucaoReal
			copiaData = copiaData.plusDays(1); // Cada loop faz a copia ter 1 dia adicionado internamente
			diasAtrasados = diasAtrasados +1; // Incrementa para obter a diferença em dias
		}
		
		return diasAtrasados;
	}
}
