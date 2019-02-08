package it.cnr.si.service.dto.anagrafica.enums;

import lombok.Getter;

/**
 * Enumerato utilizzato per i valori dei ruoli di Sistema necessari per il funzionamento
 * dell'applicazione.
 *
 * @author daniele
 * @since 20/04/18
 */
@Getter
public enum Ruoli {
  SUPER_UTENTE("Super Utente", "super"),
  ADMIN("Amministratore", "admin"),
  UFFICIO_GESTIONE_SEDI("Ufficio Gestione Sedi", "ufficio-sedi"),
  UFFICIO_RSU("Ufficio RSU", "ufficio-rsu"),
  ADMIN_FLUSSI("Amministratore Flussi", "flows"),
  REST_SYNC("Gestore sincronizzazione", "rest-sync"),
  SUPERVISORE_ENTITA_LOCALI("Supervisore Entita' Locali", "geo-manager"),
  USERS_VIEWER("Consultazione dati anagrafici", "users-viewer");

  private final String descr;
  private final String sigla;

  Ruoli(String descr, String sigla) {
    this.descr = descr;
    this.sigla = sigla;
  }
}
