
package domain;
import java.util.Comparator;

public class ComparatorLivroPorEditoraCrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return o1.getEditora().compareTo(o2.getEditora());
    }
}
