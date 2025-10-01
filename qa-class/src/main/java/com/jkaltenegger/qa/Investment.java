package com.jkaltenegger.qa;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.net.URL;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.IOUtils;

public class Investment {

  private Portfolio portfolio;
  private static final String PORTFOLIO_URL =
      "https://gist.githubusercontent.com/tacksoo/" +
      "e683536975ff4f8607d142e4b0c72a5f/raw/" +
      "c61e2ba0802c05716a0e98a6082376aa1b14fe6b/stocks.csv";

  public Investment(Portfolio portfolio) { this.portfolio = portfolio; }

  public void loadPortfolioFromWeb() {
    try {
      URL url = new URL(PORTFOLIO_URL);
      String csv = IOUtils.toString(url, "UTF-8");
      Reader r = new StringReader(csv);
      CSVParser csvParse =
          new CSVParser(r, CSVFormat.DEFAULT.withFirstRecordAsHeader());
      for (CSVRecord record : csvParse) {
        String symbol = record.get("symbol");
        double shares = Double.parseDouble(record.get("shares"));
        Stock stock = new Stock(symbol, StockUtility.getCompanyName(symbol),
                                StockUtility.getCurrentPrice(symbol),
                                StockUtility.getVolume(symbol),
                                StockUtility.getMarketCap(symbol),
                                StockUtility.getDivYield(symbol));
        stock.setPrice(shares);
        portfolio.add(stock);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
