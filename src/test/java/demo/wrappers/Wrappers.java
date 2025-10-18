package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Wrappers {
    public static Boolean currentUrl(WebDriver driver, String pageName) {
        if (driver.getCurrentUrl().toLowerCase().contains(pageName)) {
            return true;
        } else {
            return false;
        }
    }

    public static void clickOnElement(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
    }

    public static void printAboutMsg(WebDriver driver, By locator) {
        List<WebElement> paragraphs = driver.findElements(locator);
        for (WebElement para : paragraphs) {
            System.out.println(para.getText());
        }
    }

    public static void scrollExtremeRight(WebDriver driver, By locator) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement topSellingSection = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        WebElement rightArrow = topSellingSection.findElement(By.xpath(".//button[@aria-label='Next']"));
        try {
            while(rightArrow.isDisplayed())
            wait.until(ExpectedConditions.visibilityOf(rightArrow)).click();
            }catch (Exception e) {
                e.printStackTrace();
            }
        }

    public static String maturedMovieOrNot(WebDriver driver, By locator) {
        WebElement lastMovie = driver.findElement(locator);
        String aRating = lastMovie.findElement(By.xpath(".//div[2]//p")).getText();
        System.out.println(" The selected movie falls under " + aRating + " Rating");
        return aRating;
    }

    public static String movieCategory(WebDriver driver, By locator) {
        WebElement lastMovie = driver.findElement(locator);
        String category = lastMovie.findElement(By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]"))
                .getText().split(" . ")[0].trim();
        System.out.println(" The selected movie falls under " + category + " Category");
        return category;
    }

    /*public static int musicSection(WebDriver driver, By locator) throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement indiasBiggestHits = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        wait.until(ExpectedConditions.visibilityOf(indiasBiggestHits.findElement(By.xpath(".//ytd-button-renderer[contains(@class,'expand-collapse-button')]")))).click();
        Thread.sleep(2000);
        
        List<WebElement> allPlaylist = wait.until(ExpectedConditions.visibilityOfAllElements(indiasBiggestHits.findElements(By.xpath(".//div[@id='content']"))));
        
        String choosenPlaylist = wait.until(ExpectedConditions.visibilityOf(allPlaylist.get(4).findElement(By.xpath(".//a[contains(@class,'wiz__title')]/span")))).getText();
        System.out.println("The Choosen Playlist is: " + choosenPlaylist);
        
        String songCount = wait.until(ExpectedConditions.visibilityOf(allPlaylist.get(4).findElement(By.xpath(".//div[@class='badge-shape-wiz__text']")))).getText();
        int count = 0;
        try {
            count = Integer.parseInt(songCount.split(" ")[0]);
        } catch (Exception e) {
            System.out.println("Failed to parse song count: " + songCount);
        }
        System.out.println("The Selected Playlist " + choosenPlaylist + " has " + count + " Songs");
        return count;
    } */

   public static int musicSection(WebDriver driver, By locator) throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    WebElement musicSection = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    // Scroll to load all visible playlists
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", musicSection);
    Thread.sleep(2000);

    // Find all playlists
    List<WebElement> allPlaylists = musicSection.findElements(By.xpath(".//ytd-rich-item-renderer"));
    System.out.println("Playlists found: " + allPlaylists.size());

    if (allPlaylists.isEmpty()) return 0;

    // Get the last playlist
    WebElement lastPlaylist = allPlaylists.get(allPlaylists.size() - 1);

    // Extract title
    String title = "";
    try {
        title = lastPlaylist.findElement(By.xpath(".//div[@id='video-title']")).getText();
    } catch (Exception e) {
        title = "(Untitled Playlist)";
    }

    // Extract song count
    int count = 0;
    try {
        String songText = lastPlaylist.findElement(By.xpath(".//div[@id='metadata-line']")).getText();
        count = Integer.parseInt(songText.replaceAll("\\D+", ""));
    } catch (Exception e) {
        System.out.println("Song count not found for: " + title);
    }

    System.out.println("Playlist: " + title + " | Songs: " + count);
    return count;
}


   /* public static void latestNews(WebDriver driver, By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement latest_News= wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", latest_News);

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -250);");
        List<WebElement>allLatestNews = latest_News.findElements(By.xpath(".//div[@id='dismissible']"));

        long totallikes = 0;
        for(int i =0; i<3; i++){
            String headerText = wait.until(ExpectedConditions.visibilityOf(allLatestNews.get(i).findElement(By.xpath(".//a[@id='author-text']/span")))).getText().trim();
            String bodyText = wait.until(ExpectedConditions.visibilityOf(allLatestNews.get(i).findElement(By.xpath(".//yt-formatted-string[contains(@class,'yt-core-attributed-string') or @id='content-text']")))).getText().trim();
            String likeCount = wait.until(ExpectedConditions.visibilityOf(allLatestNews.get(i).findElement(By.xpath(".//div[@id='toolbar']/span[@id='vote-count-middle']")))).getText().trim();
            
            long count = convertViews(likeCount);
            totallikes += count;
            System.out.println(headerText + "\n" + bodyText + "\n" + count + " || ");
        }
        System.out.println("Total likes for the first three post " + totallikes);
    } */

   public static int latestNews(WebDriver driver, By newsTabLocator) {
        int totalLikes = 0;

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

       
            WebElement newsTab = wait.until(ExpectedConditions.elementToBeClickable(newsTabLocator));
            newsTab.click();
            System.out.println("Clicked on the 'News' tab.");
            Thread.sleep(4000);

           
            WebElement latestNewsSection = driver.findElement(
                By.xpath("//span[@id='title' and normalize-space()='Latest news posts']/ancestor::ytd-rich-shelf-renderer")
            );

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", latestNewsSection);
            Thread.sleep(2000);

       
            List<WebElement> posts = latestNewsSection.findElements(By.xpath(".//ytd-rich-item-renderer"));
            System.out.println("Total posts found in 'Latest news posts' section: " + posts.size());

            int count = Math.min(3, posts.size());

            for (int i = 0; i < count; i++) {
                WebElement post = posts.get(i);
                String title = "(No Title Found)";
                String body = "(No Body Found)";
                int likes = 0;

                try {
                    title = post.findElement(By.xpath(".//span[@id='title']")).getText().trim();
                } catch (Exception ignored) {}

                try {
                    body = post.findElement(By.xpath(".//yt-formatted-string[@id='description-text']")).getText().trim();
                } catch (Exception ignored) {}

                try {
                    WebElement likeElement = post.findElement(By.xpath(".//span[contains(@aria-label,'like')]"));
                    String likeLabel = likeElement.getAttribute("aria-label");
                    likes = extractLikes(likeLabel);
                } catch (Exception ignored) {}

                System.out.println("\nPost #" + (i + 1));
                System.out.println("Title: " + title);
                System.out.println("Body: " + body);
                System.out.println("Likes: " + likes);

                totalLikes += likes;
            }

            System.out.println("\nTotal Likes on first 3 posts: " + totalLikes);

        } catch (Exception e) {
            System.out.println("Error while fetching latest news posts: " + e.getMessage());
        }

        return totalLikes;
    }

    
    private static int extractLikes(String likeText) {
        try {
            if (likeText == null) return 0;
            String digits = likeText.replaceAll("[^0-9]", "");
            return digits.isEmpty() ? 0 : Integer.parseInt(digits);
        } catch (Exception e) {
            return 0;
        }
    }

   
  public static void scrollDown(WebDriver driver, int pixels) {
    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, arguments[0]);", pixels);
}

public static List<WebElement> findElements(WebDriver driver, By locator) {
    try {
        return driver.findElements(locator);
    } catch (Exception e) {
        System.out.println("No elements found for locator: " + locator);
        return List.of(); // return empty list if nothing found
    }
}

public static long convertViews(String views) {
    if (views == null || views.trim().isEmpty()) return 0;

    try {
        views = views.toLowerCase().replace("views", "").trim();
        views = views.replace(",", "").replaceAll("\\s+", " ");

        double number = 0;
        if (views.contains("cr")) {
            number = Double.parseDouble(views.replaceAll("[^0-9.]", ""));
            return (long) (number * 10_000_000); // 1 Cr = 10 million
        } else if (views.contains("crore")) {
            number = Double.parseDouble(views.replaceAll("[^0-9.]", ""));
            return (long) (number * 10_000_000);
        } else if (views.contains("lakh")) {
            number = Double.parseDouble(views.replaceAll("[^0-9.]", ""));
            return (long) (number * 100_000);
        } else if (views.contains("k")) {
            number = Double.parseDouble(views.replaceAll("[^0-9.]", ""));
            return (long) (number * 1_000);
        } else if (views.contains("m")) {
            number = Double.parseDouble(views.replaceAll("[^0-9.]", ""));
            return (long) (number * 1_000_000);
        } else if (views.contains("b")) {
            number = Double.parseDouble(views.replaceAll("[^0-9.]", ""));
            return (long) (number * 1_000_000_000);
        } else {
            return (long) Double.parseDouble(views.replaceAll("[^0-9.]", ""));
        }
    } catch (Exception e) {
        System.out.println("Error converting views string '" + views + "': " + e.getMessage());
        return 0;
    }
}
}
    
