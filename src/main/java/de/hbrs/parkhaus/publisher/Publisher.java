package de.hbrs.parkhaus.publisher;

import de.hbrs.parkhaus.view.View;

public interface Publisher {
    /**
     * this method adds a view to the list of views
     * @param view is a view to add
     */
    void addView(View view);

    /**
     * this method updates all views
     */
    void update();
}
