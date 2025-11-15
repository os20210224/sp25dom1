package domain;

/**
 *
 * @author Ognjen Sretenovic
 */
public class Model {
    private int a;
    private int b;
    private int c;

    public Model() {
    }

    public Model(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }
    
    
}
