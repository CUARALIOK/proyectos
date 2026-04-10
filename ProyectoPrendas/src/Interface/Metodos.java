package Interface;
import java.util.List;

import Dominio.Ropa;

public interface Metodos {
public void guardar(Ropa ropas);

public List<Ropa> mostrar();

public Ropa buscar (int indice);

public void editar(int indice, Ropa ropa);

public void eliminar(int indice);




}
