package org.ictdemy.springblog.models.dto.mappers;

import org.ictdemy.springblog.data.entities.ArticleEntity;
import org.ictdemy.springblog.models.dto.ArticleDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Mapper nás zbavuje písania boilerplate kódu pre prevod dát z DTO do atribútov entity (a naopak). V Jave na toto existuje viacero knižníc, ako tento boilerplate kód / prevod zautomatizovať, my využijeme najpopulárnejšiu knižnicu MapStruct, ktorá nám potrebný kód vygeneruje pri kompilácií
 * Pridali sme si do pom.xml okrem závislosti pre MapStruct aj značku <build></build>, čo je konfigurácia potrebná pre jej fungovanie a prevzatá z dokumentácie knižnice

   AKO FUNGUJE MapStruct?
 * MapStruct nájde pri spustení appky všetky rozhrania s anotáciou @Mapper
 * Podľa hlavičiek metód, ktoré v rozhraniach pripravíme, nám automaticky vygeneruje logiku na prevod tried (v našom prípade prevod medzi DTO a entitou)
 * Prevod tried = nakopírovanie hodnôt z atribútov inštancie jednej triedy do atribútov druhej
 */

/*
Vytvoríme si rozhranie ArticleMapper
Označíme ho anotáciou @Mapper. Do anotácie sme pridali parameter s hodnotou componentModel = "spring", čím hovoríme, že chceme vygenerovať implementáciu pre framework Spring Boot. Knižnica MapStruct totiž podporuje viacero rôznych frameworkov

Naše rozhranie bude obsahovať hlavičku metódy toEntity(), ktorá prevedie DTO na entitu.
Dôležité je, že táto metóda:
    - vracia typ ArticleEntity a
    - v parametri na vstupe berie ArticleDTO (lebo ten chceme previesť na ArticleEntity)

Knižnica MapStruct sama vygeneruje kód, ktorý vezme atribúty z objektu typu ArticleDTO, nájde ROVNOMENNÉ atribúty v objekte typu ArticleEntity a do nich dané hodnoty uloží
 */

@Mapper(componentModel = "spring")
public interface ArticleMapper {
    /*
    Nemusíme teda ručne písať vďaka metóde toEntity() tento kód:

    ArticleEntity newArticle = new ArticleEntity();
    newArticle.setTitle(article.getTitle());
    newArticle.setContent(article.getContent());
    newArticle.setDescription(article.getDescription());

    Stačí zavolať iba:

    ArticleEntity newArticle = articleMapper.toEntity(article);
     */
    ArticleEntity toEntity(ArticleDTO source);

    ArticleDTO toDTO(ArticleEntity source);

    /*
    Metóda updateArticleDTO bude upravovať aktuálny článok. Bude brať dva parametre a nebude nič vracať
    Prvý parameter bude pôvodný článok, ktorý budeme upravovať
    Druhý parameter bude mať anotáciu @MappingTarget a hovorí, že toto je inštancia, do ktorej skopírujeme upravené atribúty z prvej inštancie / parametra bez anotácie
     */
    void updateArticleDTO(ArticleDTO source, @MappingTarget ArticleDTO target);

    /*
    Táto metóda skopíruje dáta z upravenej DTO prepravky do entity (tabuľky v databáze)
    Keďže dáta ideme kopírovať do tabuľky, inštancia typu ArticleEntity bude mať @MappingTarget anotáciu
     */
    void updateArticleEntity(ArticleDTO source, @MappingTarget ArticleEntity target);

}
