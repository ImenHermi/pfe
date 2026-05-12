package com.pfe.startup.dto;
public class SecteurStatDTO {
    private String name; private long count; private int pct;
    public SecteurStatDTO() {}
    public SecteurStatDTO(String name, long count, int pct){ this.name=name; this.count=count; this.pct=pct; }
    public String getName()  { return name; }
    public long   getCount() { return count; }
    public int    getPct()   { return pct; }
}