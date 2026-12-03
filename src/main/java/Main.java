import datasource.FileHandler;
import domain_model.CompetitionAdministration;
import domain_model.MemberAdministration;
import controller.Controller;
import domain_model.QuotaAdministration;
import domain_model.TrainingAdministration;
import userinterface.UserInterface;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        FileHandler fileHandlerMember = new FileHandler("data_files/members.csv");
        FileHandler fileHandlerQuota = new FileHandler("data_files/quotas.csv");
        FileHandler fileHandlerTraining = new FileHandler("data_files/training.csv");
        FileHandler fileHandlerCompetition = new FileHandler("data_files/competition.csv");

        MemberAdministration memberAdministration = new MemberAdministration(fileHandlerMember);
        QuotaAdministration quotaAdministration = new QuotaAdministration(fileHandlerQuota);
        TrainingAdministration trainingAdministration = new TrainingAdministration(memberAdministration, fileHandlerTraining);
        CompetitionAdministration competitionAdministration = new CompetitionAdministration(memberAdministration, fileHandlerCompetition);

        Controller controller = new Controller(memberAdministration, quotaAdministration, trainingAdministration, competitionAdministration);

        controller.loadMembers();
        controller.loadTrainingResult();
        // controller.loadCompetitionResults();

        UserInterface ui = new UserInterface(controller);

        // Viser menuen i UserInterface
        ui.showStartMenu();
    }
}
