
package domain;
import java.util.Comparator;

public class ComparatorLivroPorCodigoCrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return Integer.compare(o1.getCodigo(), o2.getCodigo());
    }
}
