package ma.fsr.tp1.cabinetMedical;

import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetMedical.repository.MedecinRepository;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;
    private final RendezVousRepository rendezVousRepository;
    private final ConsultationRepository consultationRepository;

    public DataInitializer(PatientRepository patientRepository,
                           MedecinRepository medecinRepository,
                           RendezVousRepository rendezVousRepository,
                           ConsultationRepository consultationRepository) {
        this.patientRepository = patientRepository;
        this.medecinRepository = medecinRepository;
        this.rendezVousRepository = rendezVousRepository;
        this.consultationRepository = consultationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("========================================");
        System.out.println("Initialisation des données de test...");
        System.out.println("========================================");

        Patient patient1 = new Patient("Ahmed Benjelloun", LocalDate.of(1990, 5, 15), "Masculin", "0612345678");
        Patient patient2 = new Patient("Fatima Alaoui", LocalDate.of(1985, 8, 20), "Féminin", "0623456789");
        Patient patient3 = new Patient("Omar Idrissi", LocalDate.of(2000, 3, 10), "Masculin", "0634567890");

        patientRepository.save(patient1);
        patientRepository.save(patient2);
        patientRepository.save(patient3);
        System.out.println("✅ 3 patients créés");

        Medecin medecin1 = new Medecin("Dr. Karim El Amrani", "Cardiologue", "k.elamrani@cabinet.ma");
        Medecin medecin2 = new Medecin("Dr. Samira Bennani", "Dermatologue", "s.bennani@cabinet.ma");
        Medecin medecin3 = new Medecin("Dr. Youssef Tazi", "Généraliste", "y.tazi@cabinet.ma");

        medecinRepository.save(medecin1);
        medecinRepository.save(medecin2);
        medecinRepository.save(medecin3);
        System.out.println("✅ 3 médecins créés");

        RendezVous rdv1 = new RendezVous(
                LocalDateTime.of(2024, 12, 25, 10, 0),
                "PLANIFIE",
                patient1,
                medecin1
        );

        RendezVous rdv2 = new RendezVous(
                LocalDateTime.of(2024, 12, 26, 14, 30),
                "CONFIRME",
                patient2,
                medecin2
        );

        RendezVous rdv3 = new RendezVous(
                LocalDateTime.of(2024, 12, 24, 9, 0),
                "TERMINE",
                patient3,
                medecin3
        );

        rendezVousRepository.save(rdv1);
        rendezVousRepository.save(rdv2);
        rendezVousRepository.save(rdv3);
        System.out.println("✅ 3 rendez-vous créés");

        Consultation consultation1 = new Consultation(
                LocalDateTime.of(2024, 12, 24, 9, 15),
                "Patient présente des symptômes de grippe. Prescription: repos et hydratation. Contrôle dans 1 semaine.",
                rdv3
        );

        consultationRepository.save(consultation1);
        System.out.println("✅ 1 consultation créée");

        System.out.println("========================================");
        System.out.println("Initialisation terminée avec succès! 🎉");
        System.out.println("========================================");
    }
}