
package dao;

import domain.ComparatorLivroPorAutorCrescente;
import domain.ComparatorLivroPorAutorDecrescente;
import domain.ComparatorLivroPorTituloCrescente;
import domain.ComparatorLivroPorTituloDecrescente;
import domain.ComparatorLivroPorPrecoCrescente;
import domain.ComparatorLivroPorPrecoDecrescente;
import domain.ComparatorLivroPorCodigoCrescente;
import domain.ComparatorLivroPorCodigoDecrescente;
import domain.ComparatorLivroPorEditoraCrescente;
import domain.ComparatorLivroPorEditoraDecrescente;
import domain.Livro;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.Vector;


public class LivroFileDao {

    public void salvarLivros(Vector<Livro> livros) throws FileNotFoundException, IOException, ClassNotFoundException {
        FileOutputStream arquivo = new FileOutputStream(LivroFileInformation.getCaminhoArquivo() + LivroFileInformation.getNomeArquivo());

        //Classe responsavel por inserir os objetos
        ObjectOutputStream objGravar = new ObjectOutputStream(arquivo);

        //Grava o objeto de vetor de livros no arquivo
        objGravar.writeObject(livros);
        objGravar.flush();
        objGravar.close();
        arquivo.flush();
        arquivo.close();
    }

    private boolean estaArquivoVazio() throws FileNotFoundException, IOException {
        //Carrega o arquivo
        String local_arquivo = LivroFileInformation.getCaminhoArquivo() + LivroFileInformation.getNomeArquivo();
        FileInputStream arquivoLeitura = new FileInputStream(local_arquivo);
        boolean estaVazio = (arquivoLeitura.read() == -1);
        arquivoLeitura.close();
        return estaVazio;
    }

    public Vector<Livro> obterLivros() throws FileNotFoundException, IOException, ClassNotFoundException {
        //Carrega o arquivo
        if (estaArquivoVazio()) {
            return new Vector();
        } else {
            //Classe responsavel por recuperar os objetos do arquivo
            String local_arquivo = LivroFileInformation.getCaminhoArquivo() + LivroFileInformation.getNomeArquivo();
            FileInputStream arquivoLeitura = new FileInputStream(local_arquivo);
            ObjectInputStream objLeitura = new ObjectInputStream(arquivoLeitura);
            Vector<Livro> vetor = (Vector<Livro>) objLeitura.readObject();
            objLeitura.close();
            arquivoLeitura.close();
            return vetor;
        }
    }

    public Vector<Livro> obterLivros(String coluna, boolean crescente) throws FileNotFoundException, IOException, ClassNotFoundException {
        Vector<Livro> livros = this.obterLivros();
        if (coluna.equals("titulo")){
            if (crescente) Collections.sort(livros, new ComparatorLivroPorTituloCrescente());
            else Collections.sort(livros, new ComparatorLivroPorTituloDecrescente());
        }
        
        else if (coluna.equals("preco")){
            if (crescente) Collections.sort(livros, new ComparatorLivroPorPrecoCrescente());
            else Collections.sort(livros, new ComparatorLivroPorPrecoDecrescente());
        }
        
        else if (coluna.equals("codigo")){
            if (crescente) Collections.sort(livros, new ComparatorLivroPorCodigoCrescente());
            else Collections.sort(livros, new ComparatorLivroPorCodigoDecrescente());
        }
        
        else if (coluna.equals("autor")){
            if (crescente) Collections.sort(livros, new ComparatorLivroPorAutorCrescente());
            else Collections.sort(livros, new ComparatorLivroPorAutorDecrescente());
        }
        
        else if (coluna.equals("editora")){
            if (crescente) Collections.sort(livros, new ComparatorLivroPorEditoraCrescente());
            else Collections.sort(livros, new ComparatorLivroPorEditoraDecrescente());
        }
        
        return livros;
    }
}
