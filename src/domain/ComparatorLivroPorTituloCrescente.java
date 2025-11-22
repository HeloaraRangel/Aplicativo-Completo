
package domain;
import java.util.Comparator;

public class ComparatorLivroPorTituloCrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return o1.getTitulo().compareTo(o2.getTitulo());
    }
}
