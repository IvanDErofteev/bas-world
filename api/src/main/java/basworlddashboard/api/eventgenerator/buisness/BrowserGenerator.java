package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Browser;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class BrowserGenerator {

    List<String> languages = new ArrayList<>(Arrays.asList("Arabic", "Bulgarian", "Danish", "German", "English", "Spanish", "Finnish", "French", "Croatian", "Italian", "Dutch", "Norwegian", "Polish", "Portuguese", "Romanian", "Russian", "Swedish"));
    List<String> browserName = new ArrayList<>(Arrays.asList("Chrome", "Microsoft Edge", "Firefox", "Opera", "Safari", "Internet Explorer"));

    public List<Browser> generateBrowsers(long numberBrowsers, long numberSessions)  {
        List<Browser> browsers = new ArrayList<>();
        for(int i = 0; i < numberBrowsers; i++) {
            Browser browser = Browser.builder()
                    .browser_id((long) i+1)
                    .name(browserName.get((int)(Math.random()*browserName.size())))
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
