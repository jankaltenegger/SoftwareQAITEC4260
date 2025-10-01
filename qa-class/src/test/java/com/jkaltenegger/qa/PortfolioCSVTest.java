package com.jkaltenegger.qa;

import junit.framework.Assert;
import org.junit.Test;

public class PortfolioCSVTest {

  @Test
  public void testCSV() {
    Portfolio portfolio = new Portfolio();
    Investment myInvestment = new Investment(portfolio);
    myInvestment.loadPortfolioFromWeb();
    Assert.assertEquals(3, portfolio.getPortfolioSize());
    portfolio.printAveragePriceOfAllStocks();
  }
}
