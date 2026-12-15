package com.qa.lab;

public class TestCaseRow {
    private final String caseId;
    private final String input;
    private final String expected;
    private final String note;

    public TestCaseRow(String caseId, String input, String expected, String note) {
        this.caseId = caseId;
        this.input = input;
        this.expected = expected;
        this.note = note;
    }

    public String getCaseId() { return caseId; }
    public String getInput() { return input; }
    public String getExpected() { return expected; }
    public String getNote() { return note; }
}