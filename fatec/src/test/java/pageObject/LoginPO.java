package pageObject;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPO extends BasePO {

protected WebDriver driver;
	
	public LoginPO(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="codigo")
	public WebElement inputCodigo;
	
	@FindBy(id="nome")
	public WebElement inputNome;
	
	@FindBy(id="quantidade")
	public WebElement inputQuantidade;
	
	@FindBy(id="valor")
	public WebElement inputValor;
	
	@FindBy(id="data")
	public WebElement inputData;
	

	@FindBy(id="btn-salvar")
	public WebElement buttonSalvar;
	
	@FindBy(id="btn-adicionar")
	public WebElement buttonAdicionar;
	
	@FindBy(css="div.modal-body div.alert-danger > span#mensagem")
	public WebElement spanMensagem;
	
	@FindBy(css="button.btn-link:nth-of-type(1)")
	public WebElement botaoEditar;
	
	
	public String obterMensagem() {
        return this.spanMensagem.getText();  
    }
	
	public void escrever(WebElement input, String texto) {
		input.clear();
		input.sendKeys(texto + Keys.TAB);
	}
	
	public String obterTituloPagina(){
		return driver.getTitle();
	}
	
	public void executarAcaoDeCadastrar1(String codigo, String nome, String quantidade, String valor, String data) {
		buttonAdicionar.click();
		buttonAdicionar.click();
		escrever (inputCodigo, codigo);
		escrever (inputNome, nome);
		escrever (inputQuantidade, quantidade);
		escrever (inputValor, valor);
		escrever (inputData, data);
		buttonSalvar.click();
	}
	
	public void executarAcaoDeCadastrar2(String codigo, String nome, String quantidade, String valor, String data) {
		escrever (inputCodigo, codigo);
		escrever (inputNome, nome);
		escrever (inputQuantidade, quantidade);
		escrever (inputValor, valor);
		escrever (inputData, data);
		buttonSalvar.click();
	}
	
	
}
