package domain_model;

import datasource.FileHandler;

public class TrainingAdministration {
    private FileHandler fileHandler;

    public TrainingAdministration(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
    }
}

/* METODER:
1. Vis oversigt over junior- og seniorhold (konkurrencesvømmere og discipliner)
2. Registrer træningstid for konkurrencesvømmere i disciplin m. dato
3. Registrer stævneresultater for konkurrencesvømmer
4. Se top 5 i discipliner for hvv. juniorer og seniorer
 */