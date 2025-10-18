package demo.utils;

import org.testng.annotations.DataProvider;
import java.util.ArrayList;
import java.util.List;

public class ExcelDataProvider {

    @DataProvider(name = "allCategories")
    public static Object[][] allCategories() {
        String fileLocation = System.getProperty("user.dir") + "/src/test/resources/data.xlsx";
        System.out.println("Fetching excel file from " + fileLocation);

        // Read all data from Excel
        Object[][] allData = ExcelReaderUtil.readExcelData(fileLocation);
        if (allData == null) {
            System.out.println("No data found in Excel!");
            return new Object[0][0];
        }

        // Filter only Movies, Music, and Games
        List<Object[]> filtered = new ArrayList<>();
        for (Object[] row : allData) {
            if (row.length == 0 || row[0] == null) continue;
            String category = row[0].toString().trim();
            if (category.equalsIgnoreCase("Movies") || category.equalsIgnoreCase("Music") || category.equalsIgnoreCase("Games")) {
                filtered.add(row);
            }
        }

        return filtered.toArray(new Object[0][]);
    }

    public static void main(String[] args) {
        Object[][] data = allCategories();
        System.out.println("Filtered Excel categories:");
        for (Object[] row : data) {
            System.out.println(row[0]);
        }
    }
}
