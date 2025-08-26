package de.hbrs.parkhaus.view;

import de.hbrs.parkhaus.publisher.AbstractGaragePublisher;

public interface View {

    /**
     * this method relies a publisher with a view
     * @param publisher a publisher to connect to the view
     */
    void subscribe(AbstractGaragePublisher publisher);

    /**
     * this method updates the content of the view
     */
    void update();

}
