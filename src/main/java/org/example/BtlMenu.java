package org.example;

public enum BtlMenu {
    Exhaustion_of_Rights("ctl00_Topmneu_BenefitsHyperLink"),
    Allowances_and_Benefits("ctl00_Topmneu_HyperLink3"),
    Insurance_Contributions("ctl00_Topmneu_InsuranceHyperLink"),
    Contact_Us("ctl00_Topmneu_ContactsHyperLink");

    private String elementId;

    BtlMenu(String elementId) {
        this.elementId = elementId;
    }

    public String getElementId() {
        return this.elementId;
    }
}