package com.pfe.startup.dto;
public class MessageDTO {
    private Long id;
    private String sender, receiver, content, type, sentAt;
    private boolean lu;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final MessageDTO d = new MessageDTO();
        public Builder id(Long v)         { d.id=v; return this; }
        public Builder sender(String v)   { d.sender=v; return this; }
        public Builder receiver(String v) { d.receiver=v; return this; }
        public Builder content(String v)  { d.content=v; return this; }
        public Builder type(String v)     { d.type=v; return this; }
        public Builder sentAt(String v)   { d.sentAt=v; return this; }
        public Builder lu(boolean v)      { d.lu=v; return this; }
        public MessageDTO build() { return d; }
    }
    public Long    getId()       { return id; }
    public String  getSender()   { return sender; }
    public String  getReceiver() { return receiver; }
    public String  getContent()  { return content; }
    public String  getType()     { return type; }
    public String  getSentAt()   { return sentAt; }
    public boolean isLu()        { return lu; }
}