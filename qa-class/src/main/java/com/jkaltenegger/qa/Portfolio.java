package com.jkaltenegger.qa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import org.apache.commons.lang3.SerializationUtils;

public class Portfolio {

  private ArrayList<Stock> stocks;

  public Portfolio() {
    stocks = new ArrayList<>();
  }

  public void load() {
  }

  public void save() {
    byte[] data = SerializationUtils.serialize(stocks);
    try {
      Files.write(Paths.get("portfolio.ser"), data);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public void add(Stock stock) {
    if (!stocks.contains(stock)) {
      stocks.add(stock);
    }
  }

  public void remove(Stock stock) {
    stocks.remove(stock);
  }

  public Stock findCheapestStock() {
    Stock cheapestStock = stocks.getFirst();
    double min = cheapestStock.getPrice();

    for (Stock stock : stocks) {
      double currentStockPrice = stock.getPrice();
      if (currentStockPrice < min) {
        cheapestStock = stock;
        min = currentStockPrice;
      }
    }

    return cheapestStock;
  }

  public Stock findMostExpensiveStock() {
    Stock mostexpStock = stocks.getFirst();
    double min = mostexpStock.getPrice();

    for (Stock stock : stocks) {
      double currentStockPrice = stock.getPrice();
      if (currentStockPrice > min) {
        mostexpStock = stock;
        min = currentStockPrice;
      }
    }

    return mostexpStock;
  }

  public void printAveragePriceOfAllStocks() {
    double sum = 0.0;

    for (Stock stock : stocks) {
      sum += stock.getPrice();
    }

    System.out.print(sum / stocks.size());
  }

  public double getTotalValueOfInvestment() {
    double sum = 0.0;

    for (Stock stock : stocks) {
      sum += stock.getPrice();
    }

    return sum;
  }

  public int getPortfolioSize() {
    return stocks.size();
  }
}
