public interface Carga {
	public float consultarCarga();
	public void atualizarCargaAtual(float percentualCarga) throws DadosInvalidos;
	public int tempoMinimoCarregamento();
	public void carregamentoPorTempo(int minutos) throws DadosInvalidos;
}
