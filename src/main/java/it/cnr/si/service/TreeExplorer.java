package it.cnr.si.service;

import it.cnr.si.service.dto.anagrafica.base.INode;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.stream.Stream;

@NoArgsConstructor
public class TreeExplorer {

  /**
   * @param base nodo di partenza
   * @param <T> Entity che implementa INode
   * @return uno stream di nodi ordinati per livello (nell'albero).
   */
  public static <T extends INode<T>> Stream<T> traverse(T base) {
    return Stream.concat(Stream.of(base), base.getChildren().stream().flatMap(
        TreeExplorer::traverse));
  }

  /**
   * @param base nodo di partenza
   * @param <T> Entity che implementa INode
   * @return uno stream contenente tutti i nodi padre del nodo specificato.
   */
  public static <T extends INode<T>> Stream<T> getParents(T base) {
    return Stream.concat(Stream.of(base.getParent()), getParents(base.getParent()));
  }

  public static <T extends INode<T>> boolean isEqualOrNestedTo(T base, T value) {
    return traverse(base).anyMatch(t -> Objects.equals(t, value));
  }

  /**
   * @param base Nodo di partenza
   * @param <T> (Gruppo o Ruolo)
   * @return true se sono presenti dei loop nella gerarchia, false altrimenti
   */
  public static <T extends INode<T>> boolean hasLoop(T base) {
    T node = base;
    while (node.getParent() != null) {
      if (node.getParent().equals(base)) {
        return true;
      }
      node = node.getParent();
    }
    return false;
  }
}
