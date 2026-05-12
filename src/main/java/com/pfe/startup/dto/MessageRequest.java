package com.pfe.startup.dto;
public class MessageRequest {
    private String receiver, content, type;
    public String getReceiver() { return receiver; }
    public String getContent()  { return content; }
    public String getType()     { return type != null ? type : "PRIVATE"; }
    public void setReceiver(String v){ receiver=v; }
    public void setContent(String v) { content=v; }
    public void setType(String v)    { type=v; }
}