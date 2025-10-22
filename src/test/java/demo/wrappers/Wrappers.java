package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.KeyStore.Entry;
import java.text.NumberFormat;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void homePage(WebDriver driver, By locator) {
        try{
        driver.get("https://www.flipkart.com/");
        Thread.sleep(3000);

        
              WebElement closePopup = driver.findElement(locator);
              closePopup.click();
        } catch (Exception e) {
               System.out.println("No popup appeared.");
        }
        
    }

   public static void enterTextWrapper(WebDriver driver ,By locator, String textToEnter) {
    System.out.println("Sending Keys");

    try {
             WebElement element = driver.findElement(locator);
            element.clear();
            element.sendKeys(textToEnter);
            element.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


        public static void clickOnElementWrapper (WebDriver driver, By locator) {
          System.out.println("Clicking");
           try {
             WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds (10));
              wait.until(ExpectedConditions.visibilityOfElementLocated (locator));
              WebElement clickableElement = driver.findElement(locator);
              clickableElement.click();
               } catch (Exception e) {
                System.out.println("Exception Occured!" + e.getMessage());
                }
         }

         public static Boolean searchStarRatingAndPrintCount(WebDriver driver, By locator, double starRating) {
         int washingMachineCount = 0;
         boolean success;

    try {
        // Wait for ratings to load (optional: add explicit wait if needed)
        List<WebElement> starRatingElements = driver.findElements(locator);

        for (WebElement starRatingElement : starRatingElements) {
            try {
                double rating = Double.parseDouble(starRatingElement.getText().trim());
                if (rating <= starRating) {
                    washingMachineCount++;
                }
            } catch (NumberFormatException e) {
                // Skip elements that don't contain valid ratings
                continue;
            }
        }

        System.out.println("Count of washing machines with rating ≤ " + starRating + ": " + washingMachineCount);
        success = true;
    } catch (Exception e) {
        System.out.println("Exception occurred while counting ratings:");
        e.printStackTrace();
        success = false;
    }

    return success;
}



            public static Boolean printTitleAndDiscountIphone (WebDriver driver, By locator, int discount) {
            Boolean success;
              try {
                  HashMap<String, String> iphoneTitleDiscountMap = new HashMap<>(); // title and discount percentage
                   List<WebElement> discountPercentageList = driver.findElements (locator); // 24
                   for (WebElement productRow: discountPercentageList) {
                   String discountPercent = productRow.getText().trim();
                   try{
                        int discountValue = Integer.parseInt(discountPercent.replaceAll("[^0-9]", "")); // [^0-9]
                        if (discountValue > discount) {
                             WebElement titleElement = productRow.findElement(By.xpath("//div[contains(@class,'KzDlHZ')]"));
                              String iphoneTitle = titleElement.getText().trim();
                              iphoneTitleDiscountMap.put(discountPercent, iphoneTitle);
                        }
                   }catch(NumberFormatException e){
                        System.out.println("Skipped invalid discount: " + discountPercent);
                   }
                   }
                     for (Map.Entry<String, String> entry : iphoneTitleDiscountMap.entrySet()) {
                     System.out.println("iPhone discount percentage :: " + entry.getKey() + " and its title :: " + entry.getValue());
        
                }
                     success = true;
                    } catch (Exception e) {
                        System.out.println("Exception Occured! ");
                           e.printStackTrace();
                        success = false;
                       }
                    return success;
            
        }
    
    

              public static Boolean printTitleAndImageUrlofCoffeeMug (WebDriver driver, By locator) {
                   Boolean success;
                try {
                 List<WebElement> userReviewElements = driver.findElements (locator); //40 coffee mugs
                 Set<Integer> userReviewSet = new HashSet<>(); // we will store unique number of user rating
                
                 for (WebElement userReviewElement: userReviewElements) {
                 try{
                    int userReview = Integer.parseInt(userReviewElement.getText().replaceAll("[^\\d]", ""));
                 userReviewSet.add(userReview);
                      }catch(NumberFormatException e){
                        System.out.println("Skipped invalid review count: " + userReviewElement.getText());
                    }
                 } 
                
                      List<Integer> userReviewCountList = new ArrayList (userReviewSet); // converting set into list
                       Collections.sort(userReviewCountList, Collections. reverseOrder()); // sorting into descending order
               System.out.println(userReviewCountList); // [1,2,3,4,.........] 2000-logging
                
               NumberFormat numberFormat = NumberFormat.getInstance( Locale.US); // which will add a comma
                LinkedHashMap<String, String> productDetailsMap = new LinkedHashMap(); // i am using this for storing elements in proper
               
                for (int i = 0; i < 5; i++) {
                String formattedUserReviewCount = "("+numberFormat.format(userReviewCountList.get(i))+")"; // (2,000)
                
                String titlePath = "//div[@class='s LAVV4']//span[contains(text(), '"+formattedUserReviewCount+ ")]/../../a[@class='wjcEIp']"; // we want to get the title text
                String imgPath = "//div[@class='s lAVV4']//span[contains(text(), '"+formattedUserReviewCount+ ")]/../..//img [@class='DByuf4']"; // we want url
                
                try{
                    String productTitle = driver.findElement(By.xpath(titlePath)).getText();
                    String productImg = driver.findElement(By.xpath(imgPath)).getAttribute("src");
                
                String key = (i+1)+" highest review count: "+formattedUserReviewCount;
                productDetailsMap.put (key, productImg);

           }catch(Exception e){
            System.out.println("Failed to extract title/image for review count: " + formattedUserReviewCount);
           }
        }
//print title and image url of coffee mug
               for (Map.Entry<String, String> entry : productDetailsMap.entrySet()) {
                   System.out.println(entry.getKey() + " and Product image url: " + entry.getValue());
                  }
              success = true;
              } catch (Exception e) {
                System.out.println("Exception Occured! ");
                e.printStackTrace();
                success = false;
            }
            return success;
        } 
        

}
    

