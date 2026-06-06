package ch.emf.clashroyale.views;

/**
 * L'interface pour la vue qui sera utilisée depuis le controller.
 *
 * @author Dimitri Colella
 */
public interface IViewForController {

    /**
     * Appelée par le controller de l'application pour démarrer la view
     */
    void start();

    /**
     * Appelée par le controller de l'application pour effacer ce qui est présent
     * dans la zone des messages
     */
    void resetMessageArea();

    /**
     * Appelée par le controller de l'application pour afficher le message voulu
     * dans la zone de message
     * 
     * @param message Le message qui doit être affiché dans la zone de message
     */
    void messageInfo(String message);

}
