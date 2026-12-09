package com.degreely.app;

import com.degreely.app.controller.UniversityService;
import com.degreely.app.model.University;
import com.degreely.app.util.Theme;
import com.degreely.app.view.MainFrame;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Setup modern FlatLaf Look and Feel with sans-serif body & Bricolage Grotesque titles
        FlatLightLaf.setup();
        UIManager.put("defaultFont", Theme.FONT_BODY);

        // Data Layer initialization check
        System.out.println("==================================================");
        System.out.println("       Degreely - Study Abroad AI Counselor       ");
        System.out.println("==================================================");
        UniversityService service = UniversityService.getInstance();
        List<University> universities = service.getAll();

        System.out.println("-> Successfully loaded " + universities.size() + " universities from JSON.");
        if (!universities.isEmpty()) {
            University u = universities.get(0);
            System.out.println("   Sample Uni: " + u.getName() + " (#" + u.getRanking() + ", " + u.getCountry() + ")");
            System.out.println("   Programs count: " + u.getPrograms().size());
        }

        // Test search method
        List<University> searchResult = service.search("Computer", "United States", "Bachelor");
        System.out.println("-> Test Search ('Computer', 'United States', 'Bachelor'): Found " + searchResult.size() + " matches.");
        System.out.println("==================================================");

        // Launch MainFrame on the Swing Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
