package projetocomputador;

public abstract class Computador {   //computador é a classe pai
        int gbMemoria;
        int numProcessadores;
        

        
        public Computador(int gbMemoria, int numProcessadores) {
			super();
			this.gbMemoria = gbMemoria;
			this.numProcessadores = numProcessadores;
		}

		abstract double calculaValor();
        
}
