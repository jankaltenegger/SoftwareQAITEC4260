package com.jkaltenegger.qa;

import org.apache.commons.lang3.SerializationUtils;
import org.junit.Test;

import java.util.Arrays;

public class SerializationTest {

    @Test
    public void testSerialization() {
        Stock open = new Stock("OPEN");
        byte[] data = SerializationUtils.serialize(open);
        System.out.println(Arrays.toString(data));
    }
}
