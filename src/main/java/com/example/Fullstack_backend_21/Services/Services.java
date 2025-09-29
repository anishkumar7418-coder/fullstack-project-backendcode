package com.example.Fullstack_backend_21.Services;

import com.example.Fullstack_backend_21.Model.Applicationtable;
import com.example.Fullstack_backend_21.Model.Messagetable;
import com.example.Fullstack_backend_21.Repository.Applicationrepository;
import com.example.Fullstack_backend_21.Repository.Messagerepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Services {


    @Autowired
    public Applicationrepository applicationrepository;

    @Autowired
    public Messagerepository messagerepository;


    public void givedatas(String Name, String Email, String Position, String Message) {

       Applicationtable applicationtable=new Applicationtable(Name,Email,Position,Message);

        applicationrepository.save(applicationtable);


    }

    public void givemessage(String Name, String Email, String Message) {

        Messagetable messagetable=new  Messagetable(Name,Email,Message);
        messagerepository.save(messagetable);

    }
}


