package com.jkaltenegger.qa;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URL;
import org.junit.Assert;
import org.junit.Test;

public class StockUtilityTest {

  @Test
  public void testStockUtility() {
    double price = StockUtility.getCurrentPrice("AAPL");
    System.out.println(price);
    Assert.assertTrue(price > 0);

    Assert.assertEquals(2, 1 + 1);
    Assert.assertEquals(3.0, 1.0 + 2.0, 0.001);
  }

  @Test
  public void testCompanyName() throws Exception {
    Assert.assertEquals("Apple Inc", StockUtility.getCompanyName("AAPL"));
    Assert.assertEquals("Opendoor Technologies Inc",
                        StockUtility.getCompanyName("OPEN"));

    ObjectMapper mapper = new ObjectMapper();
    JsonNode json =
        mapper.readTree(new URL("https://finnhub.io/api/v1/stock/" +
                                "metric?symbol=AAPL&metric=all&token=" +
                                "d2f15k1r01qmrq4pc8n0d2f15k1r01qmrq4pc8ng"));
    System.out.println(json.get("metric").get("currentDividendYieldTTM"));
  }

  @Test
  public void printStockPrices() {
    System.out.println("OPEN");
    System.out.println(StockUtility.getCurrentPrice("OPEN"));
    System.out.println("GME");
    System.out.println(StockUtility.getCurrentPrice("GME"));
    System.out.println("SNAP");
    System.out.println(StockUtility.getCurrentPrice("SNAP"));
  }
}
