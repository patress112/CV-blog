package org.ictdemy.springblog.data.repositories;

import org.ictdemy.springblog.data.entities.ArticleEntity;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository sú INTERFACE triedy (POZOR NA TO!!!) určené pre prácu s databázou, napr nám veľmi uľahčujú prácu s CRUD metódami - Create, Read, Update, Delete
 * Spring pridáva základné vyhľadávacie príkazy všetkým rozhraniam, ktoré dedia z CrudRepository rozhrania
 * CrudRepository má 2 generické parametre - prvý parameter definuje, pre akú entitu (triedu, ktorá reprezentuje tabuľku) sa majú základné operácie pridať. Druhý parameter definuje typ unikátneho identifikačného znaku - u nás primárneho kľúča
 *
 * CrudRepository rohranie nám ponúka aj tieto metódy:
 * save() - uloží / aktualizuje jeden záznam / entitu do databázy
 * findById() - vyhľadá záznam podľa unikátneho ID, metóda vracia typ Optional pre prípad, ak by sa záznam nenašiel v databáze
 * findAll() - nájde všetky záznamy
 * count() - spočíta všetky záznamy, podobne ako SELECT COUNT(*) FROM...
 * deleteById() / delete - vymazávajú záznamy z databázy. Prvá v parametri dostáva ID, druhá konkrétnu entitu (objektň
 */
public interface ArticleRepository extends CrudRepository<ArticleEntity, Long> {

}
