package de.hbrs.parkhaus.view;

import de.hbrs.parkhaus.publisher.AbstractGaragePublisher;
import de.hbrs.parkhaus.publisher.GaragePublisher;

public abstract class AbstractStatView implements StatView {

    protected GaragePublisher publisher;

    public void subscribe(AbstractGaragePublisher publisher) {
        this.publisher = publisher;
        publisher.addView(this);
        update();
    }
}
