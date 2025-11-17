package controller;

import Form.Form;
import domain.Model;

/**
 *
 * @author Ognjen Sretenovic
 */
public class Controller {

    private static Controller instance;
    private static Form forma;
    private static Model model;

    private Controller() {
        super();
    }
    
    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public static void main(String[] args) {
        model = new Model();
        forma = new Form(getInstance());
    }

    public void add(int a, int b) {
        model.setA(a);
        model.setB(b);
        model.setC(a + b);
        forma.update(model.getC());
    }

    public void subtract(int a, int b) {
        model.setA(a);
        model.setB(b);
        model.setC(a - b);
        forma.update(model.getC());
    }
    
}
