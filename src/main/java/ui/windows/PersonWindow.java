package ui.windows;

import backend.services.PeopleService;
import backend.services.PlanetService;
import com.googlecode.lanterna.gui2.*;
import models.Person;
import models.Planet;
import ui.UIController;

import java.util.ArrayList;
import java.util.List;

public class PersonWindow extends BasicWindow {

    private final UIController ui;
    private final Person person;
    private final PlanetService service;

    public PersonWindow(UIController ui, Person person, PlanetService service) {
        super("All People");
        this.ui = ui;
        this.person = person;
        this.service = service;
        setHints(List.of(Hint.CENTERED));
        setComponent(build());
    }

    private Component build() {
        Panel panel = new Panel();
        panel.setLayoutManager(
                new LinearLayout(Direction.VERTICAL)
        );
        ActionListBox alb = new ActionListBox();
        panel.addComponent(alb);

        // use person.homeworld() to get the URL
        // use the URL to make an API request
        // use the result in our abl list
        // http://swapi.dev/api/planets/1/

        Planet planet = service.getPlanet(person.homeworld());

        alb.addItem("Name: " + person.name(), () -> {
        });
        alb.addItem("Homeworld: " + planet.name(), () -> ui.showPlanetWindow(person.homeworld()));

        {
        }
        alb.addItem("Birthyear: " + person.birthYear(), () -> {
        });

        panel.addComponent(new Button("Back", () -> ui.closeWindow(this)));

        return panel;
    }
}
