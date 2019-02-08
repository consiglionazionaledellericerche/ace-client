package it.cnr.si.service.dto.anagrafica.base;

import java.util.Collection;

public interface INode<T> {

  T getParent();

  Collection<T> getChildren();
}
