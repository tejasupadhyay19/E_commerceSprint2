
package com.login.MyMavenProject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest {

    // Test Case 1: Verify Product Display
    @Test
    public void productDisplayTest() {

        boolean productDisplayed = checkProductDisplay();

        Assert.assertTrue(productDisplayed);

        System.out.println("Product Display Test Passed");
    }

    // Test Case 2: Verify Product Details
    @Test
    public void productDetailsTest() {

        String productName = getProductName();

        Assert.assertEquals(productName, "Laptop");

        System.out.println("Product Details Test Passed");
    }

    // Test Case 3: Verify Product Price
    @Test
    public void productPriceTest() {

        double price = getProductPrice();

        Assert.assertTrue(price > 0);

        System.out.println("Product Price Test Passed");
    }

    // Test Case 4: Verify Product Selection
    @Test
    public void productSelectionTest() {

        boolean selected = selectProduct();

        Assert.assertTrue(selected);

        System.out.println("Product Selection Test Passed");
    }

    // Sample product methods
    public boolean checkProductDisplay() {
        return true;
    }

    public String getProductName() {
        return "Laptop";
    }

    public double getProductPrice() {
        return 50000.00;
    }

    public boolean selectProduct() {
        return true;
    }
}
