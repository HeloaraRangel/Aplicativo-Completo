
package domain;
import java.util.Comparator;

public class ComparatorLivroPorEditoraDecrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return ((-1) * o1.getEditora().compareTo(o2.getEditora()));
    }
}
