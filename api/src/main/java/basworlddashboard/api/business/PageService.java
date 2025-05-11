package basworlddashboard.api.business;

import basworlddashboard.api.model.Page;

import java.util.List;
import java.util.Optional;

public interface PageService {
    List<Page> getAllPages();
    Optional<Page> getPageById(Long id);
    Page createPage(Page page);
    Page updatePage(Page updatedPage);
    void deletePage(Long id);
}
