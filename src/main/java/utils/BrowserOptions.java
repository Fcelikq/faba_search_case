package utils;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BrowserOptions {
    public static ChromeOptions getChromeOptions() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-notification");
        chromeOptions.addArguments("--disable-gpu");
        chromeOptions.addArguments("--disable-popup-blocking");
        chromeOptions.addArguments("--no-sandbox");
        chromeOptions.addArguments("--ignore-certificate-errors");
        chromeOptions.addArguments("--ignore-certificate-errors-spki-list");
        chromeOptions.addArguments("--suppress-message-center-popups");
        chromeOptions.setAcceptInsecureCerts(true);
        return chromeOptions;
    }

    public static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addPreference("dom.webnotifications.enabled", false);
        firefoxOptions.addPreference("layers.acceleration.disabled", true);
        firefoxOptions.addPreference("dom.disable_open_during_load", false);
        firefoxOptions.setAcceptInsecureCerts(true);
        firefoxOptions.addPreference("security.default_personal_cert", "Select Automatically");
        firefoxOptions.addPreference("network.stricttransportsecurity.preloadlist", false);
        firefoxOptions.addPreference("browser.tabs.warnOnClose", false);
        firefoxOptions.addPreference("browser.tabs.warnOnCloseOtherTabs", false);
        firefoxOptions.addPreference("browser.tabs.warnOnOpen", false);

        return firefoxOptions;
    }
}
