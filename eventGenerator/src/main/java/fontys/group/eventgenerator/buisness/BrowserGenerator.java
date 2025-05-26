package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.Browser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BrowserGenerator {

    List<String> languages = Arrays.asList("Arabic", "Bulgarian", "Danish", "German", "English", "Spanish", "Finnish", "French", "Croatian", "Italian", "Dutch", "Norwegian", "Polish", "Portuguese", "Romanian", "Russian", "Swedish");
    List<String> mockBrowsers = Arrays.asList("Google Chrome", "Microsoft Edge", "Firefox", "Safari", "Opera");

    public List<Browser> generateBrowsers(long numberBrowsers, long numberSessions)  {
        List<Browser> browsers = new ArrayList<>();
        for(int i = 0; i < numberBrowsers; i++) {
            Browser browser = Browser.builder()
                    .browser_id((long) i+1)
                    .session_id((long)(Math.random() * numberSessions + 1))
                    .name(String.valueOf(mockBrowsers.get((int)(Math.random() * mockBrowsers.size()))))
                    .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                    .viewport_width((long)(Math.random() * 1120 + 801))
                    .viewport_height((long)(Math.random() * 480 + 601))
                    .language(languages.get((int)(Math.random() * languages.size())))
                    .cookies_enabled(true)
                    .javascript_enabled(true)
                    .do_not_track_enabled(false)
                    .build();
            browsers.add(browser);
        }

        return browsers;
    }
}
