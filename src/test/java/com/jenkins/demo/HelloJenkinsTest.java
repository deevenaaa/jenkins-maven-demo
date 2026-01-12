package com.jenkins.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HelloJenkinsTest {

    @Test
    void testGreeting() {
        HelloJenkins hello = new HelloJenkins();
        assertEquals("Hello from Jenkins Maven Job!", hello.getGreeting());
    }

    @Test
    void testAddition() {
        HelloJenkins hello = new HelloJenkins();
        assertEquals(8, hello.add(5, 3));
        assertEquals(0, hello.add(-5, 5));
    }
}
