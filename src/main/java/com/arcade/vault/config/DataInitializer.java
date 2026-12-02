package com.arcade.vault.config;

import com.arcade.vault.model.Cacciatore;
import com.arcade.vault.model.Comandante;
import com.arcade.vault.model.Missione;
import com.arcade.vault.model.Party;
import com.arcade.vault.repository.CacciatoreRepository;
import com.arcade.vault.repository.ComandanteRepository;
import com.arcade.vault.repository.MissioneRepository;
import com.arcade.vault.repository.PartyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final MissioneRepository missioneRepository;
    private final CacciatoreRepository cacciatoreRepository;
    private final PartyRepository partyRepository;
    private final ComandanteRepository comandanteRepository;

    @Override
    public void run(String... args) {
        inizializzaComandanti();
        inizializzaCacciatori();
        inizializzaParties();
        inizializzaMissioni();
    }

    private void inizializzaComandanti() {
        if (comandanteRepository.count() == 0) {
            log.info("Popolamento comandanti iniziali...");
            comandanteRepository.saveAll(List.of(
                    Comandante.builder().nome("Comandante Valerius").ruolo("Gran Maestro di Gilda").livello(85).roccaforte("Bastione d’Oriente").build(),
                    Comandante.builder().nome("Maestra Kaelen").ruolo("Cancelliera degli Arcani").livello(78).roccaforte("Torre dei Saggi").build()
            ));
        }
    }

    private void inizializzaCacciatori() {
        if (cacciatoreRepository.count() == 0) {
            log.info("Popolamento cacciatori iniziali...");

            // Cacciatori già arruolati nei ranghi
            cacciatoreRepository.saveAll(List.of(
                    Cacciatore.builder().name("Leanne Graham").username("@Bret").email("Sincere@april.biz")
                            .address(new Cacciatore.Address("Gwenborough"))
                            .company(new Cacciatore.Company("Romaguera-Crona"))
                            .rango(3).arruolato(true).build(),
                    Cacciatore.builder().name("Ervin Howell").username("@Antonette").email("Shanna@melissa.tv")
                            .address(new Cacciatore.Address("Wisokyburgh"))
                            .company(new Cacciatore.Company("Deckow-Crist"))
                            .rango(4).arruolato(true).build(),
                    Cacciatore.builder().name("Clementine Bauch").username("@Samantha").email("Nathan@yesenia.net")
                            .address(new Cacciatore.Address("McKenziehaven"))
                            .company(new Cacciatore.Company("Romaguera-Jacobson"))
                            .rango(4).arruolato(true).build()
            ));

            // Cacciatori dell'Albo (non ancora arruolati)
            cacciatoreRepository.saveAll(List.of(
                    Cacciatore.builder().name("Varis Vento Grigio").username("@varis").email("varis@realm.net")
                            .address(new Cacciatore.Address("Avamposto Ovest")).company(new Cacciatore.Company("Compagnia del Corvo"))
                            .rango(4).arruolato(false).build(),
                    Cacciatore.builder().name("Lyra Ombra Chiama").username("@lyra").email("lyra@night.org")
                            .address(new Cacciatore.Address("Torre Velata")).company(new Cacciatore.Company("Guardiani della Notte"))
                            .rango(5).arruolato(false).build(),
                    Cacciatore.builder().name("Thorne Spada Spezzata").username("@thorne").email("thorne@steel.com")
                            .address(new Cacciatore.Address("Roccaforte Sud")).company(new Cacciatore.Company("Vanguard Reali"))
                            .rango(3).arruolato(false).build(),
                    Cacciatore.builder().name("Mirela Cuore di Drago").username("@mirela").email("mirela@fire.io")
                            .address(new Cacciatore.Address("Picchi Cinerei")).company(new Cacciatore.Company("Cacciatori di Scaglie"))
                            .rango(5).arruolato(false).build(),
                    Cacciatore.builder().name("Aiden Falco Notturno").username("@aiden").email("aiden@falcon.net")
                            .address(new Cacciatore.Address("Valle Scura")).company(new Cacciatore.Company("Occhio di Falco"))
                            .rango(3).arruolato(false).build(),
                    Cacciatore.builder().name("Kaelen il Predone").username("@kaelen").email("kaelen@raiders.org")
                            .address(new Cacciatore.Address("Terre Bruciate")).company(new Cacciatore.Company("Predoni del Sud"))
                            .rango(4).arruolato(false).build(),
                    Cacciatore.builder().name("Selene Raggio di Luna").username("@selene").email("selene@moon.io")
                            .address(new Cacciatore.Address("Bosco Sussurrante")).company(new Cacciatore.Company("Sacerdotesse Lunari"))
                            .rango(2).arruolato(false).build(),
                    Cacciatore.builder().name("Grommash Ascia di Ferro").username("@grom").email("grom@iron.org")
                            .address(new Cacciatore.Address("Monti Ruggenti")).company(new Cacciatore.Company("Clan Ruggine"))
                            .rango(4).arruolato(false).build(),
                    Cacciatore.builder().name("Valeria Lama Silenziosa").username("@valeria").email("valeria@blade.net")
                            .address(new Cacciatore.Address("Città Alta")).company(new Cacciatore.Company("Lame Velate"))
                            .rango(5).arruolato(false).build(),
                    Cacciatore.builder().name("Dorian il Saggio").username("@dorian").email("dorian@arcane.io")
                            .address(new Cacciatore.Address("Torre dei Sapienti")).company(new Cacciatore.Company("Ordine Arcano"))
                            .rango(3).arruolato(false).build()
            ));
        }
    }

    private void inizializzaParties() {
        if (partyRepository.count() == 0) {
            log.info("Popolamento party iniziali...");
            partyRepository.save(
                    Party.builder()
                            .nomeParty("I Lupi della Notte")
                            .membri(List.of("Leanne Graham", "Ervin Howell"))
                            .rangoMedio(4)
                            .rangoMax(4)
                            .dataCreazione(LocalDate.of(2026, 10, 15))
                            .build()
            );
        }
    }

    private void inizializzaMissioni() {
        if (missioneRepository.count() == 0) {
            log.info("Popolamento missioni iniziali...");
            missioneRepository.saveAll(List.of(
                    Missione.builder()
                            .titolo("Assalto al Drago di Ossidiana")
                            .regione("Picchi Cinerei del Nord")
                            .descrizione("Un antico drago corazzato ha distrutto le carovane reali. Richiesto team d’élite per sigillare la voragine vulcanica.")
                            .gradoPericolo(5).ricompensaOro(5400).completata(false).prioritaAlta(true)
                            .dataAssegnazione(LocalDate.of(2026, 10, 10)).tempoStimatoGiorni(7).difficoltaBoss("Mitico")
                            .assegnata(true).squadraAssegnata(List.of("[Party] I Lupi della Notte")).mandante("Consiglio Reale")
                            .build(),

                    Missione.builder()
                            .titolo("Recupero del Tomo degli Abissi")
                            .regione("Catacombe di Smeraldo")
                            .descrizione("Gli arcani custodi richiedono il recupero di un tomo proibito sottratto da una setta di negromanti.")
                            .gradoPericolo(3).ricompensaOro(2100).completata(true).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 14)).tempoStimatoGiorni(4).difficoltaBoss("Eroico")
                            .assegnata(true).squadraAssegnata(List.of("Clementine Bauch")).mandante("Arcani Custodi")
                            .build(),

                    Missione.builder()
                            .titolo("Scorta agli Alchimisti di Corte")
                            .regione("Foresta delle Spore Luminescenti")
                            .descrizione("Proteggi il convoglio di carri carichi di rarissime erbe curative lungo il valico infestato da goblin predoni.")
                            .gradoPericolo(2).ricompensaOro(1250).completata(false).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 18)).tempoStimatoGiorni(3).difficoltaBoss("Normale")
                            .assegnata(false).mandante("Alchimisti di Corte")
                            .build(),

                    Missione.builder()
                            .titolo("Epurazione del Re Lich Ghal Maraz")
                            .regione("Rovine della Fortezza Cremisi")
                            .descrizione("Un signore dei non-morti sta radunando un esercito di spettri nelle segrete sotterranee. Sconfiggi il comandante.")
                            .gradoPericolo(5).ricompensaOro(6800).completata(false).prioritaAlta(true)
                            .dataAssegnazione(LocalDate.of(2026, 10, 21)).tempoStimatoGiorni(10).difficoltaBoss("Mitico")
                            .assegnata(false).mandante("Ordine dei Paladini")
                            .build(),

                    Missione.builder()
                            .titolo("Incursione al covo dei Lupi Alpha")
                            .regione("Altopiano dei Venti Latranti")
                            .descrizione("I branchi alfa stanno bloccando i rifornimenti verso i villaggi di confine. Caccia i capi branco.")
                            .gradoPericolo(2).ricompensaOro(1400).completata(false).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 23)).tempoStimatoGiorni(3).difficoltaBoss("Normale")
                            .assegnata(false).mandante("Sindaco di Viterbo")
                            .build(),

                    Missione.builder()
                            .titolo("Disattivazione del Portale del Vuoto")
                            .regione("Valle dei Sussurri Astrali")
                            .descrizione("Un varco dimensionale instabile vomita creature deformi. Rompi i cristalli di risonanza prima del plenilunio.")
                            .gradoPericolo(4).ricompensaOro(3900).completata(false).prioritaAlta(true)
                            .dataAssegnazione(LocalDate.of(2026, 10, 25)).tempoStimatoGiorni(6).difficoltaBoss("Eroico")
                            .assegnata(false).mandante("Torre degli Astromanti")
                            .build(),

                    Missione.builder()
                            .titolo("Caccia al Kraken delle Acque Salmastre")
                            .regione("Baia dei Naufragi")
                            .descrizione("Un gigantesco cefalopode abissale terrorizza i galeoni commerciali. Richiesti arpioni balista.")
                            .gradoPericolo(4).ricompensaOro(4200).completata(true).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 12)).tempoStimatoGiorni(5).difficoltaBoss("Eroico")
                            .assegnata(true).squadraAssegnata(List.of("Thorne Spada Spezzata")).mandante("Ammiragliato del Mare")
                            .build(),

                    Missione.builder()
                            .titolo("Scorta alla Carovana del Reame")
                            .regione("Gran Sentiero dei Mercanti")
                            .descrizione("Scorta l’oro delle tasse imperiali attraverso la gola dei banditi senza subire perdite.")
                            .gradoPericolo(1).ricompensaOro(800).completata(true).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 5)).tempoStimatoGiorni(2).difficoltaBoss("Normale")
                            .assegnata(true).squadraAssegnata(List.of("Varis Vento Grigio")).mandante("Tesoreria Imperiale")
                            .build(),

                    Missione.builder()
                            .titolo("Sterminio dei Goblin delle Miniere")
                            .regione("Miniera Abbandonata di Ferro")
                            .descrizione("Una tribù di goblin ha occupato i pozzi estrattivi bloccando il ferro grezzo per le fucine.")
                            .gradoPericolo(2).ricompensaOro(1100).completata(false).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 26)).tempoStimatoGiorni(3).difficoltaBoss("Normale")
                            .assegnata(false).mandante("Gilda dei Fabbri")
                            .build(),

                    Missione.builder()
                            .titolo("Eclissi sulla Torre degli Specchi")
                            .regione("Ghiacciai Eterni")
                            .descrizione("Forze oscure stanno oscurando il faro magico che protegge il confine orientale dalle bufere.")
                            .gradoPericolo(5).ricompensaOro(7200).completata(false).prioritaAlta(true)
                            .dataAssegnazione(LocalDate.of(2026, 10, 27)).tempoStimatoGiorni(9).difficoltaBoss("Mitico")
                            .assegnata(false).mandante("Consiglio Reale")
                            .build(),

                    Missione.builder()
                            .titolo("Caccia al Cinghiale Gigante delle Nevi")
                            .regione("Foresta Bianca")
                            .descrizione("Una fiera leggendaria calpestato i campi coltivati del villaggio di valle. Catturala.")
                            .gradoPericolo(3).ricompensaOro(2400).completata(false).prioritaAlta(false)
                            .dataAssegnazione(LocalDate.of(2026, 10, 28)).tempoStimatoGiorni(4).difficoltaBoss("Eroico")
                            .assegnata(false).mandante("Anziani del Villaggio")
                            .build()
            ));
        }
    }
}
