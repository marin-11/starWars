package ui.windows;

import backend.services.PeopleService;
import com.googlecode.lanterna.gui2.*;
import models.Person;
import ui.UIController;

import java.util.ArrayList;
import java.util.List;

public class PersonWindow extends BasicWindow {

    private final UIController ui;
    private final Person person;

    public PersonWindow(UIController ui,  Person person) {
        super("All People");
        this.ui = ui;
        this.person = person;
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

        alb.addItem(person.name(), () -> {});
        alb.addItem(person.homeworld(), () -> {});
        alb.addItem(person.birthYear(), () -> {});

        panel.addComponent(new Button("Back", () -> ui.closeWindow(this)));

        return panel;
    }
}
