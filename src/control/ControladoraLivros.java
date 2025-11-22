

package control;
import dao.*;
import domain.Livro;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Vector;


public class ControladoraLivros {
    private Vector<Livro> livros;
    private int marcador;
    LivroFileDao livroDao;
    
    private String obterNomeColunaBanco(String coluna) {
        if (coluna.equals("Titulo"))
            return "titulo";
        if (coluna.equals("Preco"))
            return "preço";
        if (coluna.equals("Codigo"))
            return "codigo";
        if (coluna.equals("Autor"))
            return "autor";
        if (coluna.equals("Editora"))
            return "editora";
        return "id";
        
    }

    public ControladoraLivros() {
        this.livroDao = new LivroFileDao();
    }
    
    private void atualizarLivro(Livro livro, Vector linha){
        livro.setTitulo(linha.get(0).toString());  
        livro.setPreco(Double.parseDouble(linha.get(1).toString()));
        livro.setCodigo(Integer.parseInt((String) linha.get(2).toString()));
        livro.setAutor(linha.get(3).toString());  
        livro.setEditora(linha.get(4).toString());  
    }
    
    private Vector criarLinhaLivro(Livro livro) {
        Vector linha = new Vector();
        linha.addElement(livro.getTitulo());
        linha.addElement(livro.getPreco());
        linha.addElement(livro.getCodigo());
        linha.addElement(livro.getAutor());
        linha.addElement(livro.getEditora());
        return linha;
    }
    
    public void inserirNovoLivro(Vector linha) throws FileNotFoundException, IOException, ClassNotFoundException{
        Livro livro = new Livro();
        this.atualizarLivro(livro, linha);
        this.livros.add(livro);
        livroDao.salvarLivros(this.livros);
    }
    
    public void setMarcador(int marcador){
        this.marcador = marcador;
    }

    public void alterarLivro(Vector linha) throws FileNotFoundException, IOException, ClassNotFoundException {
        Livro livro = livros.get(marcador);
        this.atualizarLivro(livro, linha);
        livroDao.salvarLivros(this.livros);
    }
    
    public void  excluirLivro() throws FileNotFoundException, IOException, ClassNotFoundException{
        livros.remove(marcador);
        livroDao.salvarLivros(this.livros);
    }
    
    private Vector<Livro> obterLivros(String coluna, boolean crescente) throws FileNotFoundException, IOException, ClassNotFoundException{
        String nomeColunaBanco = this.obterNomeColunaBanco(coluna);
        livros = livroDao.obterLivros(nomeColunaBanco, crescente);
        return livros; 
    }

    public Vector obterLinhasLivros(String coluna, boolean crescente) throws FileNotFoundException, IOException, ClassNotFoundException {
        Vector<Livro> livros = obterLivros(coluna, crescente);
        Vector linhas = new Vector();
        
        // Montando as linhas
        for(int i = 0; i < livros.size(); i++){
            Livro livro = livros.get(i);
            linhas.addElement(this.criarLinhaLivro(livro));
        }
        return linhas;
    }
    
}
