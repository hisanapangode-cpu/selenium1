package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)                  //RUN CLASS FOR JUNIT
@CucumberOptions(features="Features",glue="StepDefinitions",plugin= {"pretty","html:target/CucumberHTMLRep.html"})

//FOLDERNAME,PACKAGE NAME,

public class TestRunner {
	
	
}