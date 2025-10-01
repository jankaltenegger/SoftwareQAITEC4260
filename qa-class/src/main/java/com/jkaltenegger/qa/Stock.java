package com.jkaltenegger.qa;

import java.io.Serializable;
import java.util.Objects;

public class Stock implements Serializable {

  private String symbol;
  private String companyName;
  private double price;
  private int volume;
  private long marketCap;
  private double divYield;

  public Stock(String symbol) {
    this.symbol = symbol;
  }

  public Stock(String symbol, String companyName, double price, int volume,
               long marketCap, double divYield) {
    this.symbol = symbol;
    this.companyName = companyName;
    this.price = price;
    this.volume = volume;
    this.marketCap = marketCap;
    this.divYield = divYield;
  }

  public String getSymbol() { return symbol; }

  public void setSymbol(String symbol) { this.symbol = symbol; }

  public String getCompanyName() { return companyName; }

  public void setCompanyName(String companyName) {
    this.companyName = companyName;
  }

  public double getPrice() { return price; }

  public void setPrice(double price) { this.price = price; }

  public int getVolume() { return volume; }

  public void setVolume(int volume) { this.volume = volume; }

  public long getMarketCap() { return marketCap; }

  public void setMarketCap(long marketCap) { this.marketCap = marketCap; }

  public double getDivYield() { return divYield; }

  public void setDivYield(double divYield) { this.divYield = divYield; }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Stock stock)) return false;
    return Objects.equals(symbol, stock.symbol);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(symbol);
  }

  public void printStock() {
    System.out.println(this.symbol + "\n" + this.companyName + "\n" +
                       this.price + "\n" + this.volume + "\n" + this.marketCap +
                       "\n" + this.divYield);
  }
}
