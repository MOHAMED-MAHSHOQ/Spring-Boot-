package org.mahshoqsweb;

public class Student {
    private Writer writer;

    public void setWriter(Writer writer) {
        this.writer = writer;
    }

    public void writeExam(){
        writer.write();
    }



}
