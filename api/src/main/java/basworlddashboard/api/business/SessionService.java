package basworlddashboard.api.business;

import basworlddashboard.api.model.Session;

import java.util.List;
import java.util.Optional;

public interface SessionService {
    List<Session> getAllSessions();
    Optional<Session> getSessionById(Long id);
    Session createSession(Session session);
    Session updateSession(Session updatedSession);
    void deleteSession(Long id);
}
