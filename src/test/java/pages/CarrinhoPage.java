package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CarrinhoPage {
    private WebDriver driver;

    public CarrinhoPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isNaPaginaDeCarrinho() {
        return driver.getCurrentUrl().contains("cart");
    }

    public void clicarEmCheckout() {
        driver.findElement(By.id("checkout")).click();
    }

    public int contarProdutosNoCarrinho() {
        return driver.findElements(By.className("cart_item")).size();
    }
}
