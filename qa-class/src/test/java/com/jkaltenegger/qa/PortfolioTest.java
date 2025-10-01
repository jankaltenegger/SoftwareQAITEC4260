package com.jkaltenegger.qa;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class PortfolioTest {

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @Before
  public void setUpStream() {
    System.setOut(new PrintStream(outContent));
  }

  @After
  public void restoreStream() {
    System.setOut(originalOut);
  }

  @Test
  public void testAddStock() {
    Portfolio portfolio = new Portfolio();
    Stock open = new Stock("OPEN");
    portfolio.add(open);
    Assert.assertEquals(1, portfolio.getPortfolioSize());
    portfolio.add(open); // duplicate stock
    Assert.assertEquals(1, portfolio.getPortfolioSize());
    Stock gme = new Stock("GME");
    Stock snap = new Stock("SNAP");
    portfolio.add(gme);
    portfolio.add(snap);
    Assert.assertEquals(3, portfolio.getPortfolioSize());
  }

  @Test
  public void testRemoveStock() {
    Portfolio portfolio = new Portfolio();
    Stock open = new Stock("OPEN");
    portfolio.add(open);
    portfolio.remove(open);
    Assert.assertEquals(0, portfolio.getPortfolioSize());
    Stock gme = new Stock("GME");
    Stock snap = new Stock("SNAP");
    portfolio.add(gme);
    portfolio.add(snap);
    portfolio.remove(snap);
    portfolio.remove(gme);
    Assert.assertEquals(0, portfolio.getPortfolioSize());
  }

  @Test
  public void testPortfolioSerialization() {
    Portfolio portfolio = new Portfolio();
    Stock open = new Stock("OPEN");
    portfolio.add(open);
    Stock gme = new Stock("GME");
    Stock snap = new Stock("SNAP");
    portfolio.add(gme);
    portfolio.add(snap);
    portfolio.save();
    Assert.assertTrue(Files.exists(Path.of("portfolio.ser")));
  }

  @Test
  public void testCheapestStock() {
    Portfolio portfolio = new Portfolio();
    Stock open = new Stock("OPEN");
    Stock gme = new Stock("GME");
    Stock snap = new Stock("SNAP");
    portfolio.add(open);
    portfolio.add(gme);
    portfolio.add(snap);
    Stock cheapestStock = portfolio.findCheapestStock();
    Assert.assertTrue(cheapestStock.getPrice() <= open.getPrice());
    Assert.assertTrue(cheapestStock.getPrice() <= gme.getPrice());
    Assert.assertTrue(cheapestStock.getPrice() <= snap.getPrice());
  }

  @Test
  public void testMostExpensiveStock() {
    Portfolio portfolio = new Portfolio();
    Stock open = new Stock("OPEN");
    Stock gme = new Stock("GME");
    Stock snap = new Stock("SNAP");
    portfolio.add(open);
    portfolio.add(gme);
    portfolio.add(snap);
    Stock mostExpStock = portfolio.findMostExpensiveStock();
    System.out.println("YOOOOOOOOOOOOO IT'S THE AVERAGE!!!!!!");
    portfolio.printAveragePriceOfAllStocks();
    Assert.assertTrue(mostExpStock.getPrice() >= open.getPrice());
    Assert.assertTrue(mostExpStock.getPrice() >= gme.getPrice());
    Assert.assertTrue(mostExpStock.getPrice() >= snap.getPrice());
  }

  @Test
  public void testAveragePriceOfAllStocks() {
    Portfolio portfolio = new Portfolio();
    Stock open = new Stock("OPEN");
    Stock gme = new Stock("GME");
    Stock snap = new Stock("SNAP");
    portfolio.add(open);
    portfolio.add(gme);
    portfolio.add(snap);
    double priceAvg = (open.getPrice() + gme.getPrice() + snap.getPrice()) / 3;
    portfolio.printAveragePriceOfAllStocks();
    Assert.assertEquals(Double.toString(priceAvg), outContent.toString());
  }
}
