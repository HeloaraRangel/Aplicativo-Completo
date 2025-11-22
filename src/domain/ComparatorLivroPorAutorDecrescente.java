
package domain;
import java.util.Comparator;

public class ComparatorLivroPorAutorDecrescente implements Comparator<Livro> {
    public int compare(Livro o1, Livro o2) {
        return ((-1) * o1.getAutor().compareTo(o2.getAutor()));
    }
}
