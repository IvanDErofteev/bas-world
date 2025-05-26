package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserGenerator {

    public List<User> generateUser(long numberUsers) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        List<String> lastNames = Arrays.asList("Do","Loines","Whetson","Sorton","Stoves","Drake","Morant","Crookshank","Cockerham","Cowderoy","Brownlow","Smiths","Hixson","Lapenna","Tawton","Coggin","Golledge","Boneham","Kamen","Flacke","Pioch","Stanfield","Ernshaw","Wardale","Dowse","Stirland","Gillie","Praundlin","Marklew","Thredder","Outhwaite","O'Callaghan","Bodle","Soames","Muslim","Yeabsley","Cankett","Brake","Worvill","Sealove","Millington","Birdwhistell","Ashby","Boughen","Yong","Caldera","Alliott","Pilkington","Kubicek","Tift","McGaughie","Tizard","Shawcross","Fuggles","Pibworth","Bawden","Baudinet","Aleevy","Amsden","Courtonne","Grundell","Fearnyhough","Van Salzberger","Huebner","Poulsen","Vinnick","Treat","Rogeon","Clerke","Vannacci","Lapides","Dugmore","Brownlow","McTavy","O'Grogane","Glancey","Steinham","Davydoch","Bradnock","Doull","Thorowgood","Realph","Lamblin","Templman","Belliard","Purdon","Petran","Stones","Flury","Jezard","Fortnum","Millyard","Halford","Ebourne","Rathmell","McPeeters","Kleinschmidt","Bardill","Bucktrout","Sinnie");
        List<String> companies = Arrays.asList("Funk-Terry","Grant-Green","Herman-Von","Sporer and Sons","Olson, Mayer and Rogahn","Hermiston, Russel and O'Kon","Toy LLC","Harris-Johns","Lind-Wolff","Hammes-Simonis","Halvorson-Reilly","Dicki, Jaskolski and Kuphal","Bogan, Tillman and Mills","Murazik and Sons","Rolfson, Boyer and Olson","Farrell-Gleichner","Green, Hackett and Predovic","Brekke, Gutmann and Anderson","Hegmann-Ritchie","Moore-O'Hara","Lang-Bahringer","Nitzsche Inc","Kuhn Group","Gottlieb-Kunde","Brown-Yost","Koch-Hessel","Leffler-McClure","Orn, Streich and Gorczany","Swift LLC","Welch-Nitzsche","McGlynn-Connelly","Wilderman-Hane","Frami-Rempel","Pouros Group","Schumm and Sons","Feeney, Wilkinson and Toy","Metz, Monahan and Fritsch","Abbott-Powlowski","Bartell-Konopelski","Hahn, Glover and Marquardt","Gibson LLC","Boehm-Bode","Weimann Group","Swaniawski, Doyle and Schroeder","Ledner, Green and Lakin","Cummings, Corwin and Christiansen","Moore and Sons","Simonis, Walter and Emard","Ullrich-Moore","Huel-Bosco","Paucek Group","Stokes, Waelchi and Tremblay","Hauck and Sons","Bailey, Ferry and Cassin","Jenkins, Leffler and Purdy","Johnson, Wolf and Schoen","Schaefer-Gislason","Price-Stroman","Bins, Hamill and Hills","Hartmann-Cartwright","McDermott Group","Goyette-Hodkiewicz","Lockman-Berge","Walsh-Brekke","Abernathy-Lindgren","Krajcik, Hansen and Pfeffer","Rosenbaum-Satterfield","Sauer-Macejkovic","Cremin-Effertz","Conn Group","Mosciski, Morar and Stamm","Rempel, Cole and Moore","Hagenes, Hagenes and Koss","Berge-Yost","Bogisich, Labadie and Homenick","Windler LLC","Abbott, Schmitt and Rosenbaum","Jenkins, Howell and Kshlerin","Oberbrunner, Tromp and Swift","Pollich-Dare","Fay and Sons","Volkman Group","Mohr Group","Nienow LLC","Senger and Sons","Gorczany-Kris","Aufderhar Group","VonRueden and Sons","Jacobson and Sons","Stanton-Macejkovic","Kohler and Sons","Nikolaus, Goyette and Carter","Cartwright-Wehner","McCullough, Fisher and Waters","Ankunding, Terry and Boyer","Koch, Murazik and Murray","Ondricka-Bosco","Larson and Sons","Jacobs-Satterfield","O'Hara-Hauck");
        long companyId = (long)(Math.random() * lastNames.size());
        List<User> users = new ArrayList<>();
        for(int i = 0; i < numberUsers; i++) {
            User user = User.builder()
                    .user_id((long) i+1)
                    .user_email(characters.charAt((int)(Math.random()*characters.length()))+"."+ lastNames.get((int)(Math.random() * lastNames.size()))+"@email.com")
                    .person_id((long)(Math.random() * 100+1))
                    .person_email(StringGenerator.generateString((int)(Math.random() * 6+10))+"@email.com")
                    .company_id(companyId)
                    .company_name(companies.get((int)companyId))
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
