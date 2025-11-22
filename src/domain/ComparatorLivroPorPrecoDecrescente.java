
package domain;
import java.util.Comparator;

public class ComparatorLivroPorPrecoDecrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return ((-1) * Double.compare(o1.getPreco(), o2.getPreco()));
    }
}
