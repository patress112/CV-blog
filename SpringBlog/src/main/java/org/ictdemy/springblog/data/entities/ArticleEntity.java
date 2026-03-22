package org.ictdemy.springblog.data.entities;

import jakarta.persistence.*;

/**
 * Štruktúra databázy sa odvíja od Java tried (code first prístup)
 * Týmto triedam sa hovorí ENTITY
 * Entita (väčšinou) reprezentuje jednu tabuľku v databáze
 * V Springu si entity triedy musíme označiť anotáciou @Entity
 *
 * Toto bude naša Entity trieda, ktorá reprezentuje tabuľku článkov v databáze. Jej atribúty sú ekvivalentom stlpcov danej tabuľky
 * Atribúty budú articleIde, title, description a content
 */

/**
 * Použité anotácie:
 *
 * @Entity - táto anotácia hovorí, že daná trieda reprezentuje tabuľku v databáze
 * @Column - tento atribút reprezentuje stĺpec v tabuľke databázy. Môžeme mu nastaviť rôzne parametre, napr parameter nullable, ktorý hovorí, či môže byť prázdny alebo nei. NIe je nutné nad každým atribútom písať @Column anotáciu, JPA automaticky vytvára stĺpec z každého atribútu triedy, ale tieto anotácie kód spriehľadnia
 * @Id - označuje, že atribút má unikátnu hodnotu, jedná sa o jedinečný identifikačný kľúč (väčšinou ID prvku v tabuľke)
 * @GeneratedValue - určuje, ako sa budú nové ID generovať. Nastavením IDENTITY sme nastavili, aby každý riadok v tabuľke mal vyššie ID než predchádzajúci
 *
 * Ďalšie užitočné anotácie:
 * @Table - definuje sa nad triedou, môžeme v nej nastaviť názov tabuľky, ak chceme, aby bol iný než názov triedy, inak JPA pomenuje tabuľku podľa názvu triedy, u nás teda article_entity
 * @Enumerated - definuje sa pri atribúte. Využíva sa primárne na ukladanie Enum výpočtových dátových typov, kde môžu nadobúdať len dané hodnoty
 * @Lob - Definuje sa pri atribúte, hovorí, že ide o väčší objekt
 */

@Entity
public class ArticleEntity {
    // ATRIBÚTY
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long articleId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String content;

    // GETTERY A SETTERY
    public long getArticleId() {
        return articleId;
    }

    public void setArticleId(long articleId) {
        this.articleId = articleId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}
