package model;

import java.util.*;

public class QuestionBank {

    public static List<Question> getAllQuestions() {

        List<Question> list = new ArrayList<>();

        list.add(new Question("What is Java?",
                new String[]{"Programming Language","Operating System","Browser","Database"}, 0));
        list.add(new Question("Which package contains Servlet classes?",
                new String[]{"java.io","javax.servlet","java.util","javax.sql"}, 1));
        list.add(new Question("Servlet runs on?",
                new String[]{"Client","Server","Browser","None"}, 1));
        list.add(new Question("Which method handles GET request?",
                new String[]{"doPost()","doGet()","service()","init()"}, 1));
        list.add(new Question("Which object is used for session tracking?",
                new String[]{"HttpServletRequest","HttpServletResponse","HttpSession","ServletConfig"}, 2));
        list.add(new Question("JSP stands for?",
                new String[]{"Java Server Page","Java Servlet Page","Java Source Page","None"}, 0));
        list.add(new Question("Which method handles POST request?",
                new String[]{"doGet()","doPost()","init()","destroy()"}, 1));
        list.add(new Question("Which protocol is used by servlet?",
                new String[]{"FTP","SMTP","HTTP","TCP"}, 2));
        list.add(new Question("Which method is called first in servlet lifecycle?",
                new String[]{"service()","doGet()","init()","destroy()"}, 2));
        list.add(new Question("Which object sends response to client?",
                new String[]{"request","response","session","config"}, 1));
        list.add(new Question("What is MVC?",
                new String[]{"Model View Controller","Most Valuable Code","Main View Control","None"}, 0));
        list.add(new Question("Which collection stores key-value pairs?",
                new String[]{"List","Set","Map","Queue"}, 2));
        list.add(new Question("Which class implements Map?",
                new String[]{"ArrayList","HashMap","HashSet","Vector"}, 1));
        list.add(new Question("Which keyword is used for inheritance?",
                new String[]{"this","super","extends","implements"}, 2));
        list.add(new Question("Which method destroys servlet?",
                new String[]{"init()","destroy()","service()","doGet()"}, 1));
        list.add(new Question("Which tag is used in JSP?",
                new String[]{"<% %>","<html>","<body>","<script>"}, 0));
        list.add(new Question("Which method creates session?",
                new String[]{"getSession()","setSession()","createSession()","newSession()"}, 0));
        list.add(new Question("Which object holds client request?",
                new String[]{"response","request","session","context"}, 1));
        list.add(new Question("Which is not Java feature?",
                new String[]{"Platform Independent","Secure","Pointer Arithmetic","Object Oriented"}, 2));
        list.add(new Question("Which loop is used for iteration?",
                new String[]{"if","for","switch","break"}, 1));
        list.add(new Question("Which keyword creates object?",
                new String[]{"this","new","class","void"}, 1));
        list.add(new Question("Which exception is unchecked?",
                new String[]{"IOException","SQLException","NullPointerException","FileNotFoundException"}, 2));
        list.add(new Question("Which file configures servlets?",
                new String[]{"index.html","web.xml","config.java","app.jsp"}, 1));
        list.add(new Question("Which server runs servlet?",
                new String[]{"Apache Tomcat","MySQL","Chrome","Windows"}, 0));
        list.add(new Question("Which method processes all requests?",
                new String[]{"doGet()","doPost()","service()","init()"}, 2));

        return list;
    }

    public static List<Question> getRandom25() {
        List<Question> all = getAllQuestions();
        Collections.shuffle(all);
        return all.subList(0, 25);
    }
}