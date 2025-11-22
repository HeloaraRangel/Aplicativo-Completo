
package domain;
import java.util.Comparator;

public class ComparatorLivroPorPrecoCrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return Double.compare(o1.getPreco(), o2.getPreco());
    }
}
