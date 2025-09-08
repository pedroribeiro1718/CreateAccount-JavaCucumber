package com.qa.pribeiro.exercicioAula01.tests;

import static org.junit.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;
import com.qa.pribeiro.exercicioAula01.helpers.ScreenshotHelper;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

public class CriarContaTestSteps {
	private ChromeDriver driver;
	private WebDriverWait wait;
	
	@Dado("que estou na página inicial da loja virtual")
	public void que_estou_na_página_inicial_da_loja_virtual() {
		driver = new ChromeDriver();
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		
		driver.manage().window().maximize();
		
		driver.navigate().to("http://www.automationpractice.pl/index.php");
	}
	
	@Dado("que acesso o link de criação de conta")
	public void que_acesso_o_link_de_criação_de_conta() {
		
		WebElement link = driver.findElement(By.xpath("//*[@id=\"header\"]/div[2]/div/div/nav/div[1]/a"));
		
		link.click();
	}
	
	@Dado("que informo o meu email e solicito a criação da conta")
	public void dado_que_informo_o_meu_email_e_solicito_a_criação_da_conta() {
		Faker faker = new Faker();
		
		WebElement email = driver.findElement(By.xpath("//*[@id=\"email_create\"]"));
		email.clear();
		
		email.sendKeys(faker.internet().emailAddress());
		WebElement botao = driver.findElement(By.xpath("//*[@id=\"SubmitCreate\"]"));
		
		botao.click();
	}
	
	@E("preencho meu primeiro nome {string}")
	public void e_preencho_meu_primeiro_nome(String primeironome) {
		WebElement firstName = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"customer_firstname\"]")));
		firstName.clear();
		firstName.sendKeys(primeironome);
	}

	@E("preencho meu sobrenome {string}")
	public void e_preencho_meu_sobrenome(String sobrenome) {		
		WebElement lastName = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"customer_lastname\"]")));
		lastName.clear();
		lastName.sendKeys(sobrenome);
	}

	@E("preencho minha senha {string}")
	public void e_preencho_minha_senha(String senha) {
		WebElement password = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"passwd\"]")));
		password.clear();
		password.sendKeys(senha);
	}

	@E("informo minha data de nascimento")
	public void e_informo_minha_data_de_nascimento() {
		Faker faker = new Faker();
				
		WebElement dayOfBirth = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("days")));
		new Select(dayOfBirth).selectByValue(String.valueOf(faker.number().numberBetween(1, 28)));

		WebElement monthOfBirth = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("months")));
		new Select(monthOfBirth).selectByValue(String.valueOf(faker.number().numberBetween(1, 12)));

		WebElement yearOfBirth = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("years")));
		new Select(yearOfBirth).selectByValue(String.valueOf(faker.number().numberBetween(1970, 2020)));
	}
	
	@Quando("solicito a realização do cadastro")
	public void quando_solicito_a_realização_do_cadastro() {
		WebElement botao = driver.findElement(By.xpath("//*[@id=\"submitAccount\"]"));
		
		botao.click();
	}
	
	@Entao("o sistema informa que a conta foi criada com sucesso")
	public void entao_o_sistema_informa_que_a_conta_foi_criada_com_sucesso() {
		
		WebElement mensagem = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"center_column\"]/p[1]")));
		
		String resultadoEsperado = "Your account has been created.";
		String resultadoObtido = mensagem.getText();
		
		assertEquals(resultadoEsperado, resultadoObtido);
		
		ScreenshotHelper.captureScreenshot(driver, "Criar conta de cliente com sucesso");
		
		driver.quit();
	}
}