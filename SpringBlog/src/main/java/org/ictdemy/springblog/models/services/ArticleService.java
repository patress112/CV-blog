package org.ictdemy.springblog.models.services;

import org.ictdemy.springblog.models.dto.ArticleDTO;

import java.util.List;

// Ani entita a ani repozitár nám nestačia na prácu s nimi. Potrebujeme tretí typ modelu a to je SLUŽBA
// Služby obsahujú celú biznis logiku a prácu s databázou. Síce môžeme repozitár používať priamo v controlleri, porušili by sme tým princípy MVC
// Spring nám dovolí automaticky pomoocu @Autowired anotácie používať všetky rozhrania z CrudRepository bez manuálneho vytvárania inštancií
// Navyše triedy, ktoré implementujú rozhranie sa lepšie testujú
// Vytvoríme si teda rozhranie služby

public interface ArticleService {

    // Metóda berie v parametri ArticleDTO objekt, ktorý nám z controllera prichádza z formulára na nový článok
    void create(ArticleDTO article);

    // Metóda pre výpis všetkých uložených článkov v databáze (zoznam ArticleDTO) - implementujeme si ju v ArticleServiceImpl triede
    List<ArticleDTO> getAll();

    /**
     * Vytvoríme si predpis funkcie getById:
     * Bude vraciať ArticleDTO (lebo do šablón chceme posielať vždy DTO inštanciu, nie Entity
     * V parametri bude prijímať konkrétne ID článku, ktoré bude typu long (presne ako je to v triede ArticleDTO definované)
     */
    ArticleDTO getById(long articleId);

    /**
     * Táto metóda slúži na edit ArticleDTO inštancie
     * Kedže upravujeme aktuálny ArticleDTO, metóda nič nevracia
     *
     * @param article - metóda berie ako parameter ArticleDTO inštanciu, ktorú chceme upraviť
     */
    void edit(ArticleDTO article);

    void delete(long articleId);

}
