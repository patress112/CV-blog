package org.ictdemy.springblog.controllers;

import jakarta.validation.Valid;
import org.ictdemy.springblog.models.dto.ArticleDTO;
import org.ictdemy.springblog.models.dto.mappers.ArticleMapper;
import org.ictdemy.springblog.models.exceptions.ArticleNotFoundException;
import org.ictdemy.springblog.models.services.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.naming.Binding;
import java.util.List;

/**
 * OPAKOVANIE
 *
 * Controller nerobí databázovú logiku.
 * On iba:
 * prijíma request
 * validuje
 * posiela dáta do service
 *
 * Service potom:
 * nájde článok v databáze
 * upraví ho
 * uloží späť
 *
 * To je správne rozdelenie vrstiev (MVC architektúra).
 */

// Tento controller obsluhuje články na našom blogu
// Všetky akcie spojené s článkami, budú dostupné na URL adrese /articles, teda každá metóda tohto controllera bude mať URL prefix /articles
// Označíme triedu anotáciou @Controller
// Označíme ju aj anotáciou @RequestMapping - čiže pre vykonanie danej metódy bude POŽADOVANÝ URL prefix /articles
@Controller
@RequestMapping("/articles")
public class ArticleController {
    /**
     * Pre prácu s databázou pridáme controlleru inštanciu typu ArticleService
     */
    // Atribúty
    @Autowired
    private ArticleService articleService;
    /**
     * Kedže budeme potrebovať v kontroleri použiť aj mapper, tak pomocou @Autowired anotácie vložíme do neho ArticleMapper inštanciu
     * Ten služi na to, aby sme vybrali dáta o článku z Entity (tabuľky) a vybrané stĺpce / atribúty z nej odovzdali do ArticleDTO prepravky, kde ich užívateľ môže upraviť
     * Následne zase upravené dáta z ArticleDTO prepravky vložíme do ArticleEntity (tabuľky) a aktualizovaný záznam uložíme
     */
    @Autowired
    private ArticleMapper articleMapper;

    @GetMapping
    public String renderIndex(Model model) {
       // Vytvoríme si nový List typu ArticleDTO (lebo do šablóny chceme posielať len DTO prepravku) s názvom articles a do neho uložíme všetky články, ktoré nám vráti metóda getAll(), ktorá spadá do articleService (služby)
        List<ArticleDTO> articles = articleService.getAll();
        // Následne si vytvoríme pomocou modelu premennú articles (ktorú použijeme v šablóne) a v nej bude uložený náš List<ArticleDTO> s názvom articles, kde sú všetky články z databázy
        model.addAttribute("articles", articles);

        return "pages/articles/index";
    }

    /**
     * Metóda pre zobrazenie konkrétneho článku
     * Bude obsluhovat GET request na URL articles/{articleId}
     * @param articleId - ID článku, ktorý anotácia @PathVariable získa z URL adresy
     * @param model - Model inštancia / prepravka, pomocou ktorej dosadíme premennú s článkom do HTML šablóny
     * @return - metóda klasicky vráti view / HTML šablónu s detailom článku
     */
    @GetMapping("{articleId}")
    public String renderDetail(
            @PathVariable long articleId,
            Model model
    ) {
        // Vytvoríme ArticleDTO inštanciu, do ktorej uložíme článok s ID získaným z URL adresy
        ArticleDTO article = articleService.getById(articleId);
        // Pomocou model.addAttribute() vytvoríme premennú article a v nej bude uložený náš nájdený článok. Túto premennú môžeme následne vložiť kamkoľvek v našej HTML šablóne
        model.addAttribute("article", article);

        return "pages/articles/detail";
    }

    // Pridáme si GET metódu pre URL adresu articles/create
    // V parametri bude inštancia triedy ArticleDTO
    // Nezabudnime pridať anotáciu @ModelAttribute, kedže v controlleri je potrebná
    @GetMapping("create")
    public String renderCreateForm(@ModelAttribute ArticleDTO article) {
        return "pages/articles/create";
    }

    /**
     * POST metóda bude v parametri mať ArticleDTO inštanciu, kde budú užívateľom vyplnené dáta
     * DTO inštancií pridáme anotáciu @Valid, čím hovoríme, že chceme kontrolovať, či sú atribúty tejto prepravky správne vyplnené podľa našich validačných kritérií
     * Druhý parameter bude inštancia typu BindingResult
     * Je to objekt, ktorý obsahuje info o formulárových chybách + užitočnú metódu hasErrors(), ktorú využijeme
     * POZOR - BindingResult inštancia musí byť až ako druhý parameter po DTO triede
     * V metóde hasErrors() sa spýtame, či užívateľ vyplnil aspoň jedno pole chybne, čiže či inštancia result uchováva info o nejakých chybách
     * Ak nie, vypíšeme titulok a popis nového článku do konzoly a presmerujeme užívateľa na stránku s článkami - tento výpis neskôr zmažeme, keď budeme ukladať články do databázy, trz slúži len na ladiace účely
     * RedirectAttributes - rozhranie pre výpis stavových flash správ. Obsahuje dve metódy - addAttribute(key, value), ktorá zobrazuje správu v URL, čo my nebudeme chcieť a addFlashAttribute(key, value), ktorá zobrazí flash správu v stránke / aplikácií. Rozhranie týchto metód pripomína kolekciu HashMap
     * @param article
     * @param result
     * @param redirectAttributes - toto je rozhranie, ktoré použijeme na výpis stavových správ, napr že sa článok uložil, zmazal atď.
     * @return
     */
    @PostMapping("/create")
    public String createArticle(
            @Valid @ModelAttribute ArticleDTO article,
            BindingResult result,
            RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            return renderCreateForm(article);
        }

        // System.out.println(article.getTitle() + " - " + article.getDescription());

        articleService.create(article); // Pridáme článok do databázy
        redirectAttributes.addFlashAttribute("success", "Article has been created"); // Správa, ktorá sa vypíše. Vložíme ju do view pomocou premennej success

        return "redirect:/articles";
    }

    /**
     * Táto metóda bude na URL adrese vykresľovať HTML šablónu pre úpravu šlánku
     * Šablóna sa vykreslí na URL /edit/IdČlánku
     * Ako parameter bude brať articleId typu long a ArticleDTO inštanciu
     * Anotácia @PathVariable vezme hodnotu articleId z URL adresy a dosadí ju ako parameter metódy
     * Ak napr budeme chcieť upraviť článok na URL edit/5, tak metóda vezme hodnotu 5 a dosadí ju do metódy renderEditForm() do prvého parametra, ktorý je označený touto anotáciou a vďaka tomu budeme môcť upraviť konkrétny článok s ID 5
     * Druhým parametrom bude ArticleDTO inštancia - kedže vo formulároch vždy používame DTO prepravky a NIKDY nie Entity (velý záznam v databázovej tabuľke)
     *
     * @param articleId - ID článku, ktoré získame z URL vďaka @PathVariable anotácií
     * @param article - inštancia typu ArticleDTO, ktorá obsahuje zmenené dáta
     * @return - metóda vráti konkrétnu šablónu pre úpravu formulára (nepíšeme HTML koncovku)
     */
    @GetMapping("edit/{articleId}")
    public String renderEditForm(@PathVariable long articleId,
                                 ArticleDTO article) {
        // Do inštancie typu ArticleDTO si uložíme článok, ktorý sme získali pomocou ArticleService.getById() nájdeme ho podľa ID v parametri metódy
        ArticleDTO fetchedArticle = articleService.getById(articleId);
        // Pomocou mappera updatujeme článok v databáze
        articleMapper.updateArticleDTO(fetchedArticle, article);

        return "pages/articles/edit";
    }

    /**
     * Toto je POST metóda (reaguje na POST request), ktorá sa zavolá po kliknutí na tlačidlo Edit
     * Slúži na odoslanie upravených DTO dát a ich uloženie do databázy
     * Metóda obsluhuje URL /edit/{articleId}
     * @param articleId - @PathVariable anotácia zoberie ID článku z URL a dosadí ju do parametra
     * @param article - další parameter je DTO inštancia, @Valid ArticleDTO - vezme údaje z formulára, vloží ich do inštancie ArticleDTO a spustí validácie (@NotBlank, @Size atd)
     * @param result - inštancia, do ktorej Spring Boot uloží výsledok validácie. BindingResult inštancia musí nasledovať HNEĎ PO DTO inštancií, o ktorej má uchovávať info o validácií. Spring totiž páruje BindingResult inštanciu s inštanciou, ktorá je hned pred BindingResult inštanciou
     * @param redirectAttributes - to isté ako pri metóde createArticle
     * @return
     */
    @PostMapping("/edit/{articleId}")
    public String editArticle(
            @PathVariable long articleId,
            @Valid ArticleDTO article,
            BindingResult result,
            RedirectAttributes redirectAttributes
    ) {
        /*
        Info o validácií je uložené v BindingResult inštancií
        Pomocou hasErrors() metódy skontrolujeme, či je všetko vyplnené tak, ako má byť, ak nie tak sa znovu zobrazí edit formulár a nič sa neuloží
         */
        if (result.hasErrors()) {
            return renderEditForm(articleId, article);
        }

        /*
        Kedže formulár ID zvyčajne neposiela (kvôli bezpečnosti), musíme ArticleDTO inštancií nastaviť ID cez setter a toto ID bude identické ako je to v parametri, ktoré pochádza z URL adres
        Následne pomocou articleService.edit() uložíme upravené dáta z ArticleDTO inštancie do databázy
         */
        article.setArticleId(articleId);
        articleService.edit(article);
        redirectAttributes.addFlashAttribute("success", "Article has been edited");

        // Presmerujeme sa na HTML šablónu s výpisom článkov
        // Nevraciame priamo view šablónu, lebo ak by užívateľ dal refresh stránky, formulár by sa odoslal opäť a článok by sa mohol uložiť znova
        return "redirect:/articles";
    }

    @GetMapping("delete/{articleId}")
    public String deleteArticle(
            @PathVariable long articleId,
            RedirectAttributes redirectAttributes) {
        articleService.delete(articleId);
        redirectAttributes.addFlashAttribute("success", "Article has been deleted");

        return "redirect:/articles";
    }

    /**
     * @ExceptionHandler - hovoríme Springu „ak sa vyhodí ArticleNotFoundException, zavolaj túto metódu
     * Namiesto toho, aby appka spadla, Spring ju presmeruje na túto výnimku
     * Keď sa výnimka zachytí, tak Spring:
     *      - vytvorí nový request
     *      - zavolá túto metódu
     *      - poskytne nám RedirectAttributes rozhranie pre flash správy
     * @param redirectAttributes - inštancia rozhrania
     * @return - presmerujeme aplikáciu na zoznam článkov
     */
    @ExceptionHandler({ArticleNotFoundException.class})
    public String handleArticleNotFoundException(
            RedirectAttributes redirectAttributes
    ) {
        // addFlashAttribute() uloží vypísanú chybovú hlášku do session pomocou premennej error, prežije jeden redirect a po presmerovaní sa automaticky vymaže
        redirectAttributes.addFlashAttribute("error", "Article Not Found");
        return "redirect:/articles";
    }


}
