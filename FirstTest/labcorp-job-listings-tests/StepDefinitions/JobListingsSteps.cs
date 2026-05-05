using System;
using TechTalk.SpecFlow;
using OpenQA.Selenium;
using OpenQA.Selenium.Support.UI;
using System.Threading;

[Binding]
public class JobListingsSteps
{
    private readonly IWebDriver _driver;
    private readonly WebDriverWait _wait;

    public JobListingsSteps(IWebDriver driver)
    {
        _driver = driver;
        _wait = new WebDriverWait(_driver, TimeSpan.FromSeconds(10));
    }

    [Given(@"I navigate to the LabCorp job listings page")]
    public void GivenINavigateToTheLabCorpJobListingsPage()
    {
        _driver.Navigate().GoToUrl("https://careers.labcorp.com/");
    }

    [When(@"I search for jobs with the keyword '(.*)'")]
    public void WhenISearchForJobsWithTheKeyword(string keyword)
    {
        var searchBox = _wait.Until(d => d.FindElement(By.Id("search-keyword")));
        searchBox.SendKeys(keyword);
        searchBox.Submit();
    }

    [Then(@"I should see job listings related to '(.*)'")]
    public void ThenIShouldSeeJobListingsRelatedTo(string keyword)
    {
        var jobListings = _wait.Until(d => d.FindElements(By.ClassName("job-listing")));
        foreach (var job in jobListings)
        {
            if (!job.Text.Contains(keyword, StringComparison.OrdinalIgnoreCase))
            {
                throw new Exception($"Job listing does not contain the keyword: {keyword}");
            }
        }
    }
}