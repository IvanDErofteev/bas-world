package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.SessionService;
import basworlddashboard.api.model.Session;
import basworlddashboard.api.persistence.SessionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class SessionServiceImpl {
    SessionRepository sessionRepository;
//
//    @Override
//    public List<Session> getAllSessions() {
//        return sessionRepository.findAll();
//    }
//
//    @Override
//    public Optional<Session> getSessionById(Long id) {
//        return sessionRepository.findById(id);
//    }
//
//    @Override
//    public Session createSession(Session session) {
//        return sessionRepository.save(session);
//    }
//
//    @Override
//    public Session updateSession(Session updatedSession) {
//        return sessionRepository.findById(updatedSession.getSession_id())
//                .map(session -> {
//                    session.setUser_id(updatedSession.getUser_id());
//                    session.setReferer(updatedSession.getReferer());
//                    session.setUtm_source(updatedSession.getUtm_source());
//                    session.setUtm_medium(updatedSession.getUtm_medium());
//                    session.setUtm_campaign(updatedSession.getUtm_campaign());
//                    session.setUtm_term(updatedSession.getUtm_term());
//                    session.setUtm_content(updatedSession.getUtm_content());
//                    session.setGoogle_click_id(updatedSession.getGoogle_click_id());
//                    session.setBing_click_id(updatedSession.getBing_click_id());
//                    session.setFacebook_click_id(updatedSession.getFacebook_click_id());
//                    session.setLinkedin_click_id(updatedSession.getLinkedin_click_id());
//                    return sessionRepository.save(session);
//                })
//                .orElseThrow(() ->
//                        new RuntimeException("Session not found with id: " + updatedSession.getSession_id()));
//    }
//
//    @Override
//    public void deleteSession(Long id) {
//        sessionRepository.deleteById(id);
//    }
}
