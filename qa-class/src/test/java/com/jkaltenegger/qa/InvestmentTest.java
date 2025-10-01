package com.jkaltenegger.qa;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class InvestmentTest {

  private static Portfolio portfolio;

  @Before
  public void setUpPortfolio() {
    portfolio = new Portfolio();
  }

  @Test
  public void testLoadPortfolioFromWeb() {
    Investment inv1 = new Investment(portfolio);
    inv1.loadPortfolioFromWeb();

    Stock cheapStock = portfolio.findCheapestStock();
    Stock expStock = portfolio.findMostExpensiveStock();
    double totalVal = portfolio.getTotalValueOfInvestment();

    Assert.assertEquals("SNAP", cheapStock.getSymbol());
    Assert.assertEquals("OPEN", expStock.getSymbol());
    Assert.assertEquals(1200, totalVal, 0.001);
  }
}
