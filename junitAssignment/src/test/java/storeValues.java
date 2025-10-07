/*public class storeValues
{
    public static void main(String[] args)
    {
        String filePathObj = "./src/test/resources/cellValuesText";

    }
}*/


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class storeValues
{
    public static void main(String[] args) throws IOException
    {
        // Setup file path
        String filePath = "./src/test/resources/cellValuesText.txt";

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver();
        driver.get("https://dsebd.org/latest_share_price_scroll_by_value.php");

        // Locate the table
        WebElement tableObj = driver.findElement(By.className("inner-scroll"));
        List<WebElement> allRows = tableObj.findElements(By.tagName("tr"));

        // FileWriter without try-catch (use throws IOException)
        FileWriter fw = new FileWriter(filePath);

        for (WebElement row : allRows)
        {
            List<WebElement> cells = row.findElements(By.tagName("td"));

            for (WebElement cell : cells)
            {
                fw.write(cell.getText() + " | "); // Write each cell
            }
            fw.write("\n"); // new line for each row
        }

        fw.close(); // Close FileWriter
        System.out.println("Data successfully written to " + filePath);

        driver.quit();
    }
}





/*
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class storeValues
{

    public static void main(String[] args) throws IOException
    {
        String filePathObj = "./src/test/resources/cellValuesText.txt";

        // Start Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open DSE page
        driver.get("https://dsebd.org/latest_share_price_scroll_by_value.php");

        // Find table
        WebElement tableObj = driver.findElement(By.className("inner-scroll"));
        List<WebElement> allRows = tableObj.findElements(By.tagName("tr"));

        // Create FileWriter (false = overwrite; true = append)
        FileWriter fwObject = new FileWriter(filePathObj, false);

        // Loop through rows and write values
        for (WebElement row : allRows)
        {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            for (WebElement cell : cells)
            {
                fwObject.write(cell.getText() + " | ");
            }
            fwObject.write("\n");
        }
        // Close file and browser
        fwObject.close();
        driver.quit();

        System.out.println("Data written successfully to: " + filePathObj);
    }
}

*/

















