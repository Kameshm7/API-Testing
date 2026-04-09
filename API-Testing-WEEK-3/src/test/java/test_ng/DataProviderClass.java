package test_ng;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "x")
    public Object[][] givingvalues() {

        Object[][] data = new Object[5][4];

        data[0][0] = "kamesh";
        data[0][1] = "API_Project_100";
        data[0][2] = "Created";
        data[0][3] = 0;

        data[1][0] = "shiva";
        data[1][1] = "API_Project_200";
        data[1][2] = "Created";
        data[1][3] = 0;

        data[2][0] = "arun";
        data[2][1] = "API_Project_300";
        data[2][2] = "OnGoing";
        data[2][3] = 0;

        data[3][0] = "Jai";
        data[3][1] = "API_Project_400";
        data[3][2] = "Completed";
        data[3][3] = 0;

        data[4][0] = "amudhan";
        data[4][1] = "API_Project_500";
        data[4][2] = "Completed";
        data[4][3] = 0;

        return data;
    }
}