using TechTalk.SpecFlow;
using OpenQA.Selenium;
using OpenQA.Selenium.Chrome;

[Binding]
public class TestHooks
{
    private IWebDriver _driver;

    [BeforeScenario]
    public void BeforeScenario()
    {
        _driver = new ChromeDriver();
        // Additional setup can be done here, such as maximizing the window or setting timeouts
    }

    [AfterScenario]
    public void AfterScenario()
    {
        if (_driver != null)
        {
            _driver.Quit();
        }
    }

    public IWebDriver GetDriver()
    {
        return _driver;
    }
}