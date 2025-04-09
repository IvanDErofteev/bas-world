package basworlddashboard.api.business;

import basworlddashboard.api.model.Browser;

import java.util.List;
import java.util.Optional;

public interface BrowserService {
    List<Browser> getAllBrowsers();
    Optional<Browser> getBrowserById(Long id);
    Browser createBrowser(Browser browser);
    Browser updateBrowser(Browser updatedBrowser);
    void deleteBrowser(Long id);
}
