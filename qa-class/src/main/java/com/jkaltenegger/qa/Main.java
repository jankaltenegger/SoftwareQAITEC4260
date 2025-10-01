package com.jkaltenegger.qa;

import java.io.IOException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class Main {
  public static void main(String[] args) throws Exception {

    printWebsite("https://www.ggc.edu/");
  }

  public static void printWebsite(String url) throws IOException {
    // Download the contents of www.ggc.edu (front page) and print it out
    Document d = Jsoup.connect(url).get();
    System.out.println(d.html());
  }
}
