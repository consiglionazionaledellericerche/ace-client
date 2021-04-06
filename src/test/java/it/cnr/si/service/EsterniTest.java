package it.cnr.si.service;

import feign.FeignException;
import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.enums.TipoContratto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.UtenteWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaDto;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaEntitaOrganizzativaDto;
import it.cnr.si.service.dto.anagrafica.scritture.UtenteDto;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class EsterniTest {
    private static final String CSV_FILE_PATH = "esterni.csv";

    private static final Logger log = LoggerFactory.getLogger(EsterniTest.class);

    @Autowired
    private AceService aceService;

    private static Map<String, TipoContratto> TIPOCONTRATTO = new HashMap<String, TipoContratto>(){
        {
            put("BOR", TipoContratto.BORSISTA);
            put("ASS", TipoContratto.ASSEGNISTA);
            put("COLL", TipoContratto.COLLABORATORE_PROFESSIONALE);
            put("PROF", TipoContratto.COLLABORATORE_PROFESSIONALE);
            put("OCCA", TipoContratto.COLLABORATORE_PROFESSIONALE);
        }
    };


    @Test
    @Ignore
    public void testImportPersonaleEsterno() throws IOException {
        try (
                Reader reader = Files.newBufferedReader(Paths.get("src","test","resources", CSV_FILE_PATH));
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT
                        .withHeader("NOME", "COGNOME", "CODICE_FISCALE", "USERNAME","UO","IDNSIP","TI_SESSO","DT_NASCITA",
                                "CD_TIPO_RAPPORTO","DT_INI_VALIDITA","DT_FIN_VALIDITA", "EMAIL")
                        .withFirstRecordAsHeader()
                        .withIgnoreHeaderCase()
                        .withTrim());
        ) {
            for (CSVRecord csvRecord : csvParser) {
                String nome = csvRecord.get("NOME");
                String cognome = csvRecord.get("COGNOME");
                String codiceFiscale = csvRecord.get("CODICE_FISCALE");
                String username = csvRecord.get("USERNAME");
                String uo = csvRecord.get("UO");
                String idnsip = csvRecord.get("IDNSIP");
                String tiSesso = csvRecord.get("TI_SESSO");
                String dtNascita = csvRecord.get("DT_NASCITA");
                String cdTipoRapporto = csvRecord.get("CD_TIPO_RAPPORTO");
                String dtIniValidita = csvRecord.get("DT_INI_VALIDITA");
                String dtFinValidita = csvRecord.get("DT_FIN_VALIDITA");
                String email = csvRecord.get("EMAIL");
                String sedeIdByIdNsip = null;
                log.info("Elaboro riga {}", csvRecord.getRecordNumber());
                try {
                    sedeIdByIdNsip =
                        Optional.ofNullable(aceService.getSedeIdByIdNsip(idnsip))
                                .orElseGet(() -> aceService.getSedeIdByCdsUo(uo));
                } catch (FeignException _ex) {
                }
                if (!Optional.ofNullable(sedeIdByIdNsip).isPresent()) {
                    continue;
                }
                Optional<String> personaId = Optional.empty();
                try {
                    personaId = Optional.ofNullable(aceService.getPersonaId(codiceFiscale));
                } catch (FeignException _ex) {
                }
                if (!personaId.isPresent()) {
                    PersonaDto personaDto = new PersonaDto();
                    personaDto.setNome(nome);
                    personaDto.setCognome(cognome);
                    personaDto.setSesso(tiSesso);
                    personaDto.setDataNascita(LocalDate.parse(dtNascita, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    personaDto.setCodiceFiscale(codiceFiscale);
                    personaDto.setUtenteUva("MIGESTERNI");
                    personaDto.setTipoContratto(
                            Optional.ofNullable(cdTipoRapporto)
                                .filter(s -> TIPOCONTRATTO.containsKey(cdTipoRapporto))
                                .map(s -> TIPOCONTRATTO.get(cdTipoRapporto))
                                .orElse(null)
                    );
                    log.info(personaDto.toString());
                    final PersonaWebDto personaWebDto = aceService.savePersona(personaDto);
                    Assert.assertNotNull(personaWebDto);

                    UtenteDto utenteDto = new UtenteDto();
                    utenteDto.setPersona(personaWebDto.getId());
                    utenteDto.setUsername(username);
                    utenteDto.setEmail(email);
                    utenteDto.setUtenteUva("MIGESTERNI");
                    log.info(utenteDto.toString());

                    final UtenteWebDto utente = aceService.createUtente(utenteDto);
                    Assert.assertNotNull(utente);

                    PersonaEntitaOrganizzativaDto personaEntitaOrganizzativaDto = new PersonaEntitaOrganizzativaDto();
                    personaEntitaOrganizzativaDto.setPersona(personaWebDto.getId());
                    personaEntitaOrganizzativaDto.setTipoAppartenenza(TipoAppartenenza.AFFERENZA_UO);
                    personaEntitaOrganizzativaDto.setEntitaOrganizzativa(Integer.valueOf(sedeIdByIdNsip));
                    personaEntitaOrganizzativaDto.setInizioValidita(
                            LocalDate.parse(dtIniValidita, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                    );
                    personaEntitaOrganizzativaDto.setFineValidita(
                            LocalDate.parse(dtFinValidita, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                    );
                    log.info(personaEntitaOrganizzativaDto.toString());
                    final PersonaEntitaOrganizzativaWebDto personaEntitaOrganizzativaWebDto =
                            aceService.savePersonaEntitaOrganizzativa(personaEntitaOrganizzativaDto);
                    Assert.assertNotNull(personaEntitaOrganizzativaWebDto);
                } else {
                    if (!aceService.personaEntitaOrganizzativaFind(Collections.singletonMap("persona", personaId.get()))
                            .stream().findAny().isPresent()) {
                        PersonaEntitaOrganizzativaDto personaEntitaOrganizzativaDto = new PersonaEntitaOrganizzativaDto();
                        personaEntitaOrganizzativaDto.setPersona(Integer.valueOf(personaId.get()));
                        personaEntitaOrganizzativaDto.setTipoAppartenenza(TipoAppartenenza.AFFERENZA_UO);
                        personaEntitaOrganizzativaDto.setEntitaOrganizzativa(Integer.valueOf(sedeIdByIdNsip));
                        personaEntitaOrganizzativaDto.setInizioValidita(
                                LocalDate.parse(dtIniValidita, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                        );
                        personaEntitaOrganizzativaDto.setFineValidita(
                                LocalDate.parse(dtFinValidita, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                        );
                        log.info(personaEntitaOrganizzativaDto.toString());
                        final PersonaEntitaOrganizzativaWebDto personaEntitaOrganizzativaWebDto =
                                aceService.savePersonaEntitaOrganizzativa(personaEntitaOrganizzativaDto);
                        Assert.assertNotNull(personaEntitaOrganizzativaWebDto);
                    }
                }
            }
        }
    }
}
