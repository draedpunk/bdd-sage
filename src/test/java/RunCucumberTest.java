import io.cucumber.junit.platform.engine.Cucumber;

/**
 * Esta classe é o runner do Cucumber.
 * Ela usa a integração com o JUnit Platform (Jupiter)
 * para executar todos os testes BDD do projeto automaticamente.
 *
 * Basta rodar "mvn test" ou executar esta classe no IntelliJ/VSCode.
 */
@Cucumber
public class RunCucumberTest {
    // Nenhum código é necessário aqui.
    // O @Cucumber já faz o "hook" com o JUnit Platform.
}