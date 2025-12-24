package ma.fsr.tp1.cabinetMedical.service;

import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ConsultationService {

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private RendezVousRepository rendezVousRepository;

    public Consultation createConsultation(Consultation consultation) {
        if (consultation.getRendezVous() != null && consultation.getRendezVous().getId() != null) {
            RendezVous rendezVous = rendezVousRepository.findById(consultation.getRendezVous().getId())
                    .orElseThrow(() -> new RuntimeException("RendezVous not found"));
            consultation.setRendezVous(rendezVous);

            rendezVous.setStatut("TERMINE");
            rendezVousRepository.save(rendezVous);
        }

        return consultationRepository.save(consultation);
    }

    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    public Optional<Consultation> getConsultationById(Long id) {
        return consultationRepository.findById(id);
    }

    public Optional<Consultation> getConsultationByRendezVousId(Long rendezVousId) {
        return consultationRepository.findByRendezVousId(rendezVousId);
    }

    public Consultation updateConsultation(Long id, Consultation consultationDetails) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        consultation.setDateConsultation(consultationDetails.getDateConsultation());
        consultation.setRapport(consultationDetails.getRapport());

        return consultationRepository.save(consultation);
    }

    public void deleteConsultation(Long id) {
        consultationRepository.deleteById(id);
    }
}