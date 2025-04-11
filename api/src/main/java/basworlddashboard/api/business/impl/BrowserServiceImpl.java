package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.BrowserService;
import basworlddashboard.api.business.BrowserService;
import basworlddashboard.api.model.Browser;
import basworlddashboard.api.persistence.BrowserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BrowserServiceImpl implements BrowserService {
    BrowserRepository browserRepository;

    @Override
    public List<Browser> getAllBrowsers() {
        return browserRepository.findAll();
    }

    @Override
    public Optional<Browser> getBrowserById(Long id) {
        return browserRepository.findById(id);
    }

    @Override
    public Browser createBrowser(Browser browser) {
        return browserRepository.save(browser);
    }

    @Override
    public Browser updateBrowser(Browser updatedBrowser) {
        return browserRepository.findById(updatedBrowser.getBrowser_id())
                .map(browser -> {
                    browser.setSession_id(updatedBrowser.getSession_id());
                    browser.setName(updatedBrowser.getName());
                    browser.setVersion(updatedBrowser.getVersion());
                    browser.setViewport_width(updatedBrowser.getViewport_width());
                    browser.setViewport_height(updatedBrowser.getViewport_height());
                    browser.setLanguage(updatedBrowser.getLanguage());
                    browser.setCookies_enabled(updatedBrowser.getCookies_enabled());
                    browser.setJavascript_enabled(updatedBrowser.getJavascript_enabled());
                    browser.setDo_not_track_enabled(updatedBrowser.getDo_not_track_enabled());
                    return browserRepository.save(browser);
                })
                .orElseThrow(() ->
                        new RuntimeException("Browser not found with id: " + updatedBrowser.getBrowser_id()));
    }


    @Override
    public void deleteBrowser(Long id) {
        browserRepository.deleteById(id);
    }

}