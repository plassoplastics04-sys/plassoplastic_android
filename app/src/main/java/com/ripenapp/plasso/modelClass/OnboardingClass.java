package com.ripenapp.plasso.modelClass;

import android.widget.ImageView;

public class OnboardingClass {
    private String heading;
    private String message;
    private int imageView;

    public OnboardingClass(String heading, String message, int imageView) {
        this.heading = heading;
        this.message = message;
        this.imageView = imageView;
    }

    public String getHeading() {
        return heading;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getImageView() {
        return imageView;
    }

    public void setImageView(int imageView) {
        this.imageView = imageView;
    }
}
