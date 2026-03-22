package org.ictdemy.springblog.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Táto DTO trieda slúži na prijímanie a odosielanie dát z formulára pre tvorbu článkov
// Keďže sme si naimportovali validačnú Spring Boot knižnicu cez Maven, máme teraz možnosť používať rôzne anotácie pre kontrolu, či užívateľ pole vyplnil správne

/**
 * @NotBlank - táto anotácia vyžaduje, aby nebol atribút prázdny. Môžeme navyše pomocou parametra message určiť, aká správa sa užívateľovi vypíše, ak niečo nevyplní podľa našich predstáv
 * @Size - určuje počet znakov daného atribútu. Môžeme takisto použiť pri nej parameter message, ale aj parameter max, kde môžeme stanoviť maximálnu dĺžku atribútu v znakoch
 *
 * Existujú aj ďalšie validačné anotácie:
 * @NotNull - kontroluje, či hodnota atribútu nie je null
 * @NotEmpty - kontroluje, či hodnota atribútu nie je prázdna. @NotBlank robí to isté + ešte kontroluje, či užívateľ nezadal tzv biele znaky (napr medzery pred a za reťazec)
 * @Min - podobné ako Max, stanovuje minimum znakov v poli
 * @Email - validuje, či je správne zadaný email. POZOR, aj adresa jozko@gmail je vyhodnotená ako platná (bez com)
 * @Positive - kontroluje, či je číslo kladné
 * @Negative - kontroluje, či je číslo záporné
 * @Future - Kontroluje, či sa jedná o dátum (LocalDateTime) v budúcnosti
 * @Past - kontroluje, či sa jedná o dátum v minulosti
 */
public class ArticleDTO {

    // Atribúty
    private long articleId;

    @NotBlank(message = "Fill in the title")
    @Size(max = 100, message = "Title is too long")
    private String title;

    @NotBlank(message = "Fill in the description")
    private String description;

    @NotBlank(message = "Fill in the content")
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
