package com.pfe.startup.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "message")
public class Message {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String sender, receiver, content, type;
    private boolean lu = false;
    @Column(updatable=false) private LocalDateTime sentAt;
    @PrePersist public void pp(){ sentAt=LocalDateTime.now(); }

    public static MessageBuilder builder(){ return new MessageBuilder(); }
    public static class MessageBuilder {
        private String sender,receiver,content,type; private boolean lu=false;
        public MessageBuilder sender(String v){sender=v;return this;} public MessageBuilder receiver(String v){receiver=v;return this;}
        public MessageBuilder content(String v){content=v;return this;} public MessageBuilder type(String v){type=v;return this;}
        public MessageBuilder lu(boolean v){lu=v;return this;}
        public Message build(){Message m=new Message();m.sender=sender;m.receiver=receiver;m.content=content;m.type=type;m.lu=lu;return m;}
    }
    public Long getId(){return id;} public String getSender(){return sender;} public String getReceiver(){return receiver;}
    public String getContent(){return content;} public String getType(){return type;} public boolean isLu(){return lu;}
    public LocalDateTime getSentAt(){return sentAt;}
    public void setLu(boolean v){lu=v;}
}