package com.junittest.Services;

import org.junit.*;

import java.util.Date;

public class CalculatorServiceTest {

    int counter = 0;

    @BeforeClass
    public static void init() {
        System.out.println("Before all test cases");
        System.out.println("Started test:" + new Date());
    }

    @Before
    public void beforeEach() {
        System.out.println("Before each test case!!");
    }

    @Test(timeout = 2000)
    public void addTwoNumbersTest() throws InterruptedException {
        System.out.println("test for addTwoNumbersTest");

        for (int i=1; i<=20; i++) {
            counter += i;
        }

        //Thread.sleep(2000);
        int result = CalculatorService.addTwoNumbers(12, 21);
        int expected = 33;

        System.out.println("Counter in first test case:" + counter);
        Assert.assertEquals(expected, result);
    }

    @Test
    public void sumAnyNumbersTest() {
        System.out.println("test for sumAnyNumbersTest");
        for (int i=1; i<=50; i++) {
            counter += i;
        }
        int sum = CalculatorService.sumAnyNumbers(13, 26, 22);
        int expected = 61;
        System.out.println("Counter in second test case:" + counter);
        Assert.assertEquals(expected, sum);
    }

    @AfterClass
    public static void cleanup() {
        System.out.println("After all test cases");
        System.out.println("Test case end: " + new Date());
    }
}
