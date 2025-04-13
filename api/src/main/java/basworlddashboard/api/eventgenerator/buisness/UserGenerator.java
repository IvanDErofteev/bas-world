package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class UserGenerator {

    public List<User> generateUser(long numberUsers) {
        List<User> users = new ArrayList<>();
        for(int i = 0; i < numberUsers; i++) {
            User user = User.builder()
                    .user_id((long) i+1)
                    .user_email(StringGenerator.generateString((int)(Math.random() * 6+10))+"@email.com")
                    .person_id((long)(Math.random() * 100+1))
                    .person_email(StringGenerator.generateString((int)(Math.random() * 6+10))+"@email.com")
                    .company_id((long)(Math.random() * 100+1))
                    .company_name(StringGenerator.generateString((int)(Math.random() * 15+6)))
                    .build();
            for (int ii = 0; ii < users.toArray().length; ii++)
            {
                if (user.getCompany_id().equals(users.get(ii).getCompany_id())){
                    user.setCompany_name(users.get(ii).getCompany_name());
                }
                if (user.getPerson_id().equals(users.get(ii).getPerson_id())){
                    user.setPerson_email(users.get(ii).getPerson_email());
                }
            }
            users.add(user);
        }
        return users;
    }
}
