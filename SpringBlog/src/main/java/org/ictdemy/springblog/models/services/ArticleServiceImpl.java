package org.ictdemy.springblog.models.services;

import org.ictdemy.springblog.data.entities.ArticleEntity;
import org.ictdemy.springblog.data.repositories.ArticleRepository;
import org.ictdemy.springblog.models.dto.ArticleDTO;
import org.ictdemy.springblog.models.dto.mappers.ArticleMapper;
import org.ictdemy.springblog.models.exceptions.ArticleNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;

// Vytvoríme si konkrétnu implementáciu rozhrania ArticleService
// Triedu nazveme ArticleServiceImpl, označíme ju anotáciou @Service a implementujeme jej naše rozhranie ArticleService
// Triede pridáme atribút s anotáciou @Autowired, pomocou ktorého budeme môcť v službe používať metódy rozhrania ArticleService
// V službe musíme implementovať VŠETKY METÓDY z rozhrania ArticleService, inak nám IDEA vyhodí chybu
@Service
public class ArticleServiceImpl implements ArticleService {


    @Autowired
    private ArticleRepository articleRepository;

    // Pre použitie mappera si ho musíme do služby injektnúť (vložiť)
    @Autowired
    ArticleMapper articleMapper;

    // Pomocou @Override prepíšeme a implementujeme metódu create() tak, ako my potrebujeme
    // OPAKOVANIE - rozhranie totiž nedefinuje spôsob implementácie konkrétnej metódy,
    @Override
    public void create(ArticleDTO article) {
        // Najprv si vytvoríme novú ArticleEntity inštanciu a v nej následne zavoláme toEntity() metódu z articleMappera, ktorá prevedie DTO z argumentu metódy na entitu (riadok v tabuľke)
        ArticleEntity newArticle = articleMapper.toEntity(article);

        // Teraz pomocou save() metódy uložíme daný článok
        articleRepository.save(newArticle);
    }

    // Keďže kód tejto metódy sa nám opakoval aj v metóde getById() aj v metóde edit(), tak sme si vytvorili privátnu pomocnú metódu, do ktorej sme tento kód upratali a v týchto metódach ju len zavoláme
    private ArticleEntity getArticleOrThrow(long articleId) {
        // Vytvoríme si ArticleEntity premennú s názvom fetchedArticle
        // V ňom bude článok, ktorý získame pomocou articleRepository.findById(articleId) a ak článok so zadaným ID neexistuje, vyhodí metóda výnimku
        // Kedže rozhranie articleRepository používa JpaRepository rozhranie, nemusíme si metódu findById() vytvárať sami
        return articleRepository
                .findById(articleId)
                .orElseThrow(ArticleNotFoundException::new); // Výnimku odchytíme v kontroleri pomocou @ExceptionHandler
    }

    // @Override - hovorí, že táto metóda prepisuje metódu z interfacu, ktorý trieda implementuje, v našom prípade prepisujeme metódu getAll() z rozhrania ArticleService
    @Override
    public List<ArticleDTO> getAll() {
        /**
         * Vytvoríme si najprv stream dát pomocou StreamSupport.stream()
         * Pomocou articleRepository.findAll() nájdeme všetky články
         * Použitím spliterator() môžeme použiť stream na dáta z databázy
         * false - hovoríme, aby program spracúval položky po jednej. Pri práci s databázou sa skoro vždy používa false, true spôsobuje často chyby alebo zbytočne zaťažuje systém
         *
         * MAPOVANIE
         * Mapovanie je funkcia streamu, ktorá vezme každý jeden prvok kolekcie (v našom prípade každý článok, ktorý je uložený v premennej i) a zmení ho na niečo iné
         * map() - funkcia, ktorá vezme ArticleEntity v premennej i a pomocou articleMapper.toDTO(i) ho prevedie na ArticleDTO. Zapíšeme to pomocou lambda výrazu (šípky -> )
         * toList() - metóda, ktorá ukončí prácu so streamom, pozbiera nám napokon všetky DTO prvky a vráti nám ich uložené v kolekcií List
         */
        return StreamSupport.stream(articleRepository.findAll().spliterator(), false)
                .map(i -> articleMapper.toDTO(i))
                .toList();
    }

    /**
     * Táto metóda vráti ArticleDTO s hľadaným ID
     *
     * @param articleId - ako parameter metóda berie articleId typu long (ako je v ArticleDTO classe definované
     * @return vráti ArticleDTO, ktorý sme získali pomocou articleMapper.toDTO() metódy
     */
    @Override
    public ArticleDTO getById(long articleId) {

        ArticleEntity fetchedArticle = getArticleOrThrow(articleId);

        // Ak článok s daným ID existuje, metóda vráti ArticleDTO získanú z ArticleEntity fetchedArticle pomocou articleMapper.toDTO(), kde je fetchedArticle v parametri
        return articleMapper.toDTO(fetchedArticle);
    }

    /**
     * Metóda edit upravuje daný článok
     * Metóda nič nevracia (void)
     *
     * @param article - metóda berie ako parameter ArticleDTO inštanciu, ktorú chceme upraviť
     */
    @Override
    public void edit(ArticleDTO article) {
        // Opať vytvoríme ArticleEntity inštanciu s názvom fetchedArticle
        // Do nej uložíme hľadaný článok s ID článku v parametri, ktorý predstavuje jeho riadok v tabuľke
        // Článok nájdeme pomocou metódy getArticleOrThrow() a ID zistíme pomocou gettera
        ArticleEntity fetchedArticle = getArticleOrThrow(article.getArticleId());

        // Pomocou articleMapper.updateArticleEntity následne updatujeme riadok v tabuľke. Prvý parameter je upravená ArticleDTO inštancia article a druhý parameter je inštancia ArticleEntity fetchedEntity, čiže riadok v databáze, kde je daný článok uložený a do ktorého nakopírujeme parametre z ArticleDTO article inštancie
        articleMapper.updateArticleEntity(article, fetchedArticle);
        // Napokon pomocou articleRepository.save(fetchedArticle) uložíme upravený riadok v tabuľke (teda ArticleEntity fetchedArticle inštanciu)
        articleRepository.save(fetchedArticle);
    }

    /**
     * Táto metóda z rozhrania ArticleService bude mazať daný článok
     * Pomocou @Override ju prepíšeme tak ako potrebujeme
     * Nebude nič vracať (void)
     * @param articleId - v parametri bude ID daného článku
     */
    @Override
    public void delete(long articleId) {
        // Do ArticleEntity inštancie si uložíme článok s daným ID
        // Chceme vymazať záznam z databázy, preto je inštancia typu ArticleEntity a nie ArticleDTO
        ArticleEntity fetchedArticle = getArticleOrThrow(articleId);
        // Pomocou metódy delete() vymažeme ArticleEntity inštanciu, ktorú metóda berie ako parameter
        articleRepository.delete(fetchedArticle);
    }


}
