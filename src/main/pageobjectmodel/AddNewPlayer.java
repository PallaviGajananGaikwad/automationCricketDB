package org.pageobject;

import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AddNewPlayer {

    private static final Logger logger = LoggerFactory.getLogger(AddNewPlayer.class);

    static {
        logger.debug("Players Screen Page Object initialized.");
    }

        public static By player_name = By.xpath("//*[@id=":rml:"]");
        public static By select_country = By.xpath("/html/body/div[3]/div[3]/div/div[1]/div/div[2]/select");
        public static By start_year = By.xpath("/html/body/div[3]/div[3]/div/div[1]/div/div[3]/div");
        public static By select_role =By.xpath ("/html/body/div[3]/div[3]/div/div[1]/div/div[4]/select");
        public static By gender = By.xpath("/html/body/div[3]/div[3]/div/div[1]/div/div[5]");
        public static By note = By.xpath ("//*[@id=:rmo:]");
        public static By btn_cancel = By.xpath ("/html/body/div[3]/div[3]/div/div[2]/button[1]");
        public static By btn_addplayer = By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]");

}
