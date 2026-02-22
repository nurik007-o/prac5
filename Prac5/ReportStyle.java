package Prac5;

import java.util.ArrayList;
import java.util.List;

class ReportStyle {
    String backgroundColor;
    String fontColor;
    int fontSize;
}

class Report {
    String header, content, footer;
    List<String> sections = new ArrayList<>();
    ReportStyle style;

    public void export() {
        System.out.println("Exporting report with style: " + style.backgroundColor);
        System.out.println(header + "\n" + String.join("\n", sections) + "\n" + footer);
    }
}

interface IReportBuilder {
    void setHeader(String header);
    void setContent(String content);
    void addSection(String name, String content);
    void setStyle(ReportStyle style);
    Report getReport();
}

class HtmlReportBuilder implements IReportBuilder {
    private Report report = new Report();
    public void setHeader(String h) { report.header = "<h1>" + h + "</h1>"; }
    public void setContent(String c) { report.content = "<p>" + c + "</p>"; }
    public void addSection(String n, String c) { report.sections.add("<div>" + n + ": " + c + "</div>"); }
    public void setStyle(ReportStyle s) { report.style = s; }
    public Report getReport() { return report; }
}

class ReportDirector {
    public void constructReport(IReportBuilder builder, ReportStyle style) {
        builder.setHeader("Annual Report");
        builder.addSection("Finance", "Profit: +20%");
        builder.setStyle(style);
    }
}