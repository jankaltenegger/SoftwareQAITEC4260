package com.jkaltenegger.qa;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URL;
import org.junit.Assert;
import org.junit.Test;

public class StockTest {

  // @Test
  // public void pricetest() throws Exception {
  // ObjectMapper mapper = new ObjectMapper();
  // URL url = new URL(
  // "https://finnhub.io/api/v1/"
  // + "quote?symbol=T&token=d2f1631r01qmrq4pcc70d2f1631r01qmrq4pcc7g");
  // JsonNode root = mapper.readTree(url);
  // double price = root.get("c").asDouble();
  // System.out.println(price);
  // Assert.assertTrue(price > 0);
  // }

  @Test
  public void stockTest() throws Exception {
    Stock[] stocks = new Stock[3];
    Stock apple = new Stock(
        "AAPL", StockUtility.getCompanyName("AAPL"),
        StockUtility.getCurrentPrice("AAPL"), StockUtility.getVolume("AAPL"),
        StockUtility.getMarketCap("AAPL"), StockUtility.getDivYield("AAPL"));
    Stock lockheed = new Stock(
        "LMT", StockUtility.getCompanyName("LMT"),
        StockUtility.getCurrentPrice("LMT"), StockUtility.getVolume("LMT"),
        StockUtility.getMarketCap("LMT"), StockUtility.getDivYield("LMT"));
    Stock palantir = new Stock(
        "PLTR", StockUtility.getCompanyName("PLTR"),
        StockUtility.getCurrentPrice("PLTR"), StockUtility.getVolume("PLTR"),
        StockUtility.getMarketCap("PLTR"), StockUtility.getDivYield("PLTR"));

    stocks[0] = apple;
    stocks[1] = lockheed;
    stocks[2] = palantir;

    for (Stock stock : stocks) {
      stock.printStock();
      System.out.println("---------");
    }
  }
}
