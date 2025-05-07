package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.PageService;
import basworlddashboard.api.model.Page;
import basworlddashboard.api.persistence.PageRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PageServiceImpl {
    PageRepository pageRepository;
//
//    @Override
//    public List<Page> getAllPages() {
//        return pageRepository.findAll();
//    }
//
//    @Override
//    public Optional<Page> getPageById(Long id) {
//        return pageRepository.findById(id);
//    }
//
//    @Override
//    public Page createPage(Page page) {
//        return pageRepository.save(page);
//    }
//
//    @Override
//    public Page updatePage(Page updatedPage) {
//        return pageRepository.findById(updatedPage.getPage_id())
//                .map(page -> {
//                    page.setTitle(updatedPage.getTitle());
//                    page.setUrl(updatedPage.getUrl());
//                    page.setCanonical_url(updatedPage.getCanonical_url());
//                    page.setDesign_size(updatedPage.getDesign_size());
//                    return pageRepository.save(page);
//                })
//                .orElseThrow(() ->
//                        new RuntimeException("Page not found with id: " + updatedPage.getPage_id()));
//    }
//
//
//    @Override
//    public void deletePage(Long id) {
//        pageRepository.deleteById(id);
//    }
}
