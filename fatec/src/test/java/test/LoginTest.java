package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import pageObject.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LoginTest extends BaseTest {
	
	public static LoginPO loginPage;
	
	@BeforeClass
	public static void prepararTestes() {
		loginPage = new LoginPO(driver);
	}
	
	@Test
	public void TC001_NaoCadastrarProdutoComOsCamposVazios() {
		loginPage.executarAcaoDeCadastrar1("", "", "","","");
		
		String mensagem = loginPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	
	
	@Test
	public void TC002_CadastraProdutoComOsCamposPreenchidos() {
		loginPage.executarAcaoDeCadastrar2("1", "teste", "2","35","05/12/2025");
			
	}
	
	@Test
	public void TC003_NaoCadastrarProdutoComUmCampoPreenchido() {
		loginPage.executarAcaoDeCadastrar2("1", "", "2","35","05/12/2025");
		
		String mensagem = loginPage.obterMensagem();
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	

		
}
	
	
	
	
	
	
	
	
//	@Test
//	public void TC003_NaoDeveLogarNoSistemaComEmailVazioESenhaIcorreta() {
//		loginPage.executarAcaoDeLogar("", "teste");
//		
//		String mensagem = loginPage.obterMensagem();
//		
//		assertEquals(mensagem, "Informe usuário e senha, os campos não podem ser brancos.");
//	}
//	
//	@Test
//	public void TC009_DeveLogarNoSistemaComEmailESenhaCorretos() {
//		loginPage.executarAcaoDeLogar("admin@admin.com","admin@123");
//		
//		assertEquals(loginPage.obterTituloPagina(),"Controle de produtos");
//	}	
	
