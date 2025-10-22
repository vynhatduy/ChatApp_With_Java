package com.chatapp.singletons;

public final class AppInstance {

    private static final AppInstance INSTANCE = new AppInstance();
    private String systemName = "ChatAppService";

    private AppInstance() {
    }

    public static AppInstance getInstance() {
        return INSTANCE;
    }

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }
}
