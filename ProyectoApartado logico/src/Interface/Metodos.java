package Interface;

import java.util.List;

import Dominio.CandiVotan;



public interface Metodos {
public void agregar(CandiVotan candivota);
public void contar(int indice);
public List<CandiVotan> mostrar();
public void limpiar();


}
