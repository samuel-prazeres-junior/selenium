package com.github.pczada_api.controller;

import com.github.pczada_api.entity.Produto;
import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/produtos")
@AllArgsConstructor
public class Selenium {
    private final WebDriver driver;

    @GetMapping
    public List<Produto> buscarProdutos(@RequestParam String busca) {
        List<Produto> produtos = new ArrayList<>();
        String url = "https://www.kabum.com.br/busca/" + busca.replace(" ", "%20");

        driver.get(url);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("article.productCard")));

        List<WebElement> cards = driver.findElements(By.cssSelector("article.productCard"));

        for (WebElement card : cards) {
            try {
                String nome = card.findElement(By.cssSelector("span.nameCard")).getText();
                String preco = card.findElement(By.cssSelector("span.priceCard")).getText();
                String link = card.findElement(By.cssSelector("a")).getAttribute("href");
                String imagem = card.findElement(By.tagName("img")).getAttribute("src");

                produtos.add(new Produto(nome, preco, link));
            } catch (Exception ignored) {
            }
        }

        return produtos;
    }

}