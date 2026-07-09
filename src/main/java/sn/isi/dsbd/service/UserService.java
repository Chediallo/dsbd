package sn.isi.dsbd.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final  String MESSAGE_SEND = "Message envoyé avec succès à ";

    public String welcomeAdmin(String name) {
        return welcome(name);
    }

    public String welcomeUser(String name) {
        return welcome(name);
    }

    public String welcome(String name){
        return MESSAGE_SEND +name;
    }

    public double getTax(String type) {
        if (type.equals("admin")) {
            return 0.2;
        }
        return 0.1;
    }
}
