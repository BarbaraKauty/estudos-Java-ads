
package principal; // Define o pacote (pasta) onde a classe está organizada.

public class LivroDigitalEx { // Início da declaração da classe chamada 'LivroDigitalEx'.
     public String autor; // Declaração de atributo público: nome do autor (texto).
     public float custoProducao; // Declaração de atributo público: custo de produção (número decimal).
     public float precoVenda; // Declaração de atributo público: preço de venda (número decimal).
     public String titulo; // Declaração de atributo público: título do livro (texto).
     public int paginas; // Declaração de atributo público: quantidade de páginas (número inteiro).
     
     public String linkDownload; // Declaração de atributo público: link para baixar o livro (texto).
     public int tamanhoMB; // Declaração de atributo público: tamanho do arquivo em Megabytes (inteiro).
     
     public float lucro() { // Início do método 'lucro' que retorna um valor decimal (float).
    	 return precoVenda - custoProducao; // Calcula e retorna a diferença entre o preço de venda e o custo.
     } // Fim do método 'lucro'.
     
     public void imprimirTitulo() { // Início do método 'imprimirTitulo', que não retorna nada (void).
    	 System.out.println("O titulo: "+ titulo); // Imprime na tela o texto fixo + o valor armazenado no atributo 'titulo'.
    	 
     } // Fim do método 'imprimirTitulo'.
     public float imposto() { // Início do método 'imposto' que retorna um valor decimal.
    	 return 0.2f*lucro()+2; // Calcula 20% do lucro somado a uma taxa fixa de 2 e retorna o resultado.
     } // Fim do método 'imposto'.
     public float tamanhoPorPagina() { // Início do método 'tamanhoPorPagina' que retorna um valor decimal.
    	 return tamanhoMB/(float)paginas; // Divide o tamanho do arquivo pela quantidade de páginas. 
                                          // O '(float)' faz uma conversão forçada para garantir precisão decimal na divisão.
     } // Fim do método 'tamanhoPorPagina'.
    
} // Fim da classe 'LivroDigitalEx'.