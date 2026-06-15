package com.testhing.api.config;

/** Seed user roles, mapped to their demo email. */
public enum Role {
    ADMIN(Config.adminEmail()),
    MANAGER(Config.managerEmail()),
    ENGINEER(Config.engineerEmail()),
    VIEWER(Config.viewerEmail());

    private final String email;

    Role(String email) {
        this.email = email;
    }

    public String email() {
        return email;
    }
}
