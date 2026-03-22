package org.ictdemy.springblog.models.exceptions;

/*
Táto trieda slúži ako výnimka, ak napr nebude článok s daným ID v databáze, napr keď bude mať ID -1
Túto triedu použijeme v privátnej metóde getArticleOrThrow() v triede ArticleServiceImpl
 */
public class ArticleNotFoundException extends RuntimeException{

}
