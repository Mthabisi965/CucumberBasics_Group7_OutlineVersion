import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/Feautures")
public class TestRunner extends AbstractTestNGCucumberTests {
}
