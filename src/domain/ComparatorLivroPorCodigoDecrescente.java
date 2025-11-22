
package domain;
import java.util.Comparator;

public class ComparatorLivroPorCodigoDecrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return ((-1) * Integer.compare(o1.getCodigo(), o2.getCodigo()));
    }
}
