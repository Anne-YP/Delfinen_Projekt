package domain_model;

import datasource.FileHandler;

public class QuotaAdministration {
    private FileHandler fileHandler;

    public QuotaAdministration (FileHandler filehandler) {
        this.fileHandler = filehandler;
    }
}

/* METODER:
1. Se forventet kontingentindtægt
2. Se liste over medlemme i restance
 */