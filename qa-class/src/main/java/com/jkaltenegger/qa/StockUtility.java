package com.jkaltenegger.qa;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URL;

public class StockUtility {

  public static final String FINNHUB_API_KEY =
      "d2f1631r01qmrq4pcc70d2f1631r01qmrq4pcc7g";
  public static final String API_URL = "https://finnhub.io/api/v1";

  private static final ObjectMapper MAPPER = new ObjectMapper();

  private static JsonNode get(String fullUrl) {
    try {
      JsonNode root = MAPPER.readTree(new URL(fullUrl));
      if (root != null && root.hasNonNull("error")) {
        throw new RuntimeException("Finnhub error: " +
                                   root.get("error").asText());
      }
      return root;
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  public static String getSymbol(String symbol) {
    JsonNode root = get(API_URL + "/stock/profile2?symbol=" + symbol +
                        "&token=" + FINNHUB_API_KEY);
    return root.path("ticker").asText("");
  }

  public static String getCompanyName(String symbol) {
    JsonNode root = get(API_URL + "/stock/profile2?symbol=" + symbol +
                        "&token=" + FINNHUB_API_KEY);
    return root.path("name").asText("");
  }

  public static double getCurrentPrice(String symbol) {
    JsonNode root =
        get(API_URL + "/quote?symbol=" + symbol + "&token=" + FINNHUB_API_KEY);
    return root.path("c").asDouble(0.0);
  }

  public static int getVolume(String symbol) {
    JsonNode root = get(API_URL + "/stock/metric?symbol=" + symbol +
                        "&metric=all&token=" + FINNHUB_API_KEY);
    double v10 =
        root.path("metric").path("10DayAverageTradingVolume").asDouble(0.0);
    return (int)Math.round(v10);
  }

  public static long getMarketCap(String symbol) {
    JsonNode root = get(API_URL + "/stock/profile2?symbol=" + symbol +
                        "&token=" + FINNHUB_API_KEY);
    double mcap = root.path("marketCapitalization").asDouble(0.0);
    return (long)Math.floor(mcap);
  }

  public static double getDivYield(String symbol) {
    JsonNode root = get(API_URL + "/stock/metric?symbol=" + symbol +
                        "&metric=all&token=" + FINNHUB_API_KEY);
    JsonNode metric = root.path("metric");
    double indicated =
        metric.path("dividendYieldIndicatedAnnual").asDouble(Double.NaN);
    if (!Double.isNaN(indicated))
      return indicated;
    double ttm = metric.path("dividendYieldTTM").asDouble(Double.NaN);
    return Double.isNaN(ttm) ? 0.0 : ttm;
  }
}
