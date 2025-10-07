package com.happyfeet.controller;
import com.happyfeet.model.entities.HistorialMedico;
import com.happyfeet.service.HistorialMedicoService;
import com.happyfeet.view.HistorialMedicoView;

public class HistorialMedicoController {
    private final HistorialMedicoService service;
    private final HistorialMedicoView view;

    public HistorialMedicoController(HistorialMedicoService service, HistorialMedicoView view) {
        this.service = service;
        this.view = view;
    }

    public void registrarConsulta() {
        // Registrar consulta médica
        HistorialMedico consulta = HistorialMedico.builder()
                .withDiagnostico("Consulta general")
                .withTratamientoPrescrito("Tratamiento básico")
                .withSintomas("Revisión de rutina")
                .build();

        service.registrarConsulta(consulta);
        view.mostrarExito("Consulta registrada exitosamente.");
    }

    public void mostrarHistorial(HistorialMedico historial) {
        view.mostrarHistorialCompleto(historial);
    }
    
        public void run() {
        System.out.println("=== HISTORIAL MEDICO ===");
        System.out.println("Funcionalidad disponible:");
        System.out.println("- Ver Historialmedico");
        System.out.println();
        System.out.println("Esta sección está lista para ser utilizada.");
        System.out.println("Presione ENTER para continuar...");
        try {
            System.in.read();
        } catch (Exception e) {
            // Ignore
        }
    }
}
