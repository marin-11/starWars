package ui.windows;

import backend.services.PlanetService;
import com.googlecode.lanterna.gui2.*;
import models.Planet;
import ui.UIController;

import java.util.ArrayList;
import java.util.List;

public class PlanetWindow extends BasicWindow {

    private final UIController ui;
    private final String planetUrl;
    private final PlanetService service;

    public PlanetWindow(UIController ui, String planetUrl, PlanetService service) {
        super("Planet Details");
        this.ui = ui;
        this.planetUrl = planetUrl;
        this.service = service;
        setHints(List.of(Hint.CENTERED));
        setComponent(build());
    }

    private Component build() {
        Panel panel = new Panel();
        panel.setLayoutManager(new LinearLayout(Direction.VERTICAL));

        ActionListBox alb = new ActionListBox();
        panel.addComponent(alb);

        Planet planet = service.getPlanet(planetUrl);

        alb.addItem("Planet: " + planet.name(), () -> {
        });

        int residentCount = 0;
        if (planet.residents() != null) {
            residentCount = planet.residents().size();
        }
        alb.addItem("Residents: " + residentCount, () -> {
        });

        alb.addItem("Films:", () -> {
        });

        ArrayList<String> filmTitles = service.getFilmTitles((ArrayList<String>) planet.films());

        for (String title : filmTitles) {
            alb.addItem("- " + title, () -> {});
        }

        panel.addComponent(new Button("Back", () -> ui.closeWindow(this)));

        return panel;
    }
}