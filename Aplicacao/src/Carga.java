public interface Carga {
	// Único propósito da classe é ser implementada para Notebook, Bateria e Camêra
	// Quem herdar, é obrigado a usar os métodos abaixo
	public float consultarCarga();
	public void atualizarCargaAtual(float percentualCarga) throws DadosInvalidos;
	public int tempoMinimoCarregamento();
	public void carregamentoPorTempo(int minutos) throws DadosInvalidos;
}
