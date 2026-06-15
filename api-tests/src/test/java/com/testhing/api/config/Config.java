package com.testhing.api.config;

import java.io.InputStream;
import java.util.Properties;

/**
 * Central configuration. Resolution order for any key (highest wins):
 *   1. JVM system property   -D<key>=value
 *   2. Environment variable  UPPER_SNAKE_CASE of the key  (baseUri -> BASE_URI)
 *   3. config.properties on the test classpath
 */
public final class Config {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) {
                PROPS.load(in);
            }
        } catch (Exception e) {
            throw new ExceptionInInitializerError("Could not load config.properties: " + e.getMessage());
        }
    }

    private Config() { }

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;

        String env = System.getenv(toEnv(key));
        if (env != null && !env.isBlank()) return env;

        String prop = PROPS.getProperty(key);
        if (prop != null && !prop.isBlank()) return prop;

        throw new IllegalStateException("Missing config key: " + key
                + " (set -D" + key + "=, env " + toEnv(key) + ", or config.properties)");
    }

    // baseUri -> BASE_URI
    private static String toEnv(String key) {
        return key.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase();
    }

    // ---- typed accessors -------------------------------------------------
    public static String baseUri()       { return get("baseUri"); }
    public static String adminEmail()    { return get("adminEmail"); }
    public static String managerEmail()  { return get("managerEmail"); }
    public static String engineerEmail() { return get("engineerEmail"); }
    public static String viewerEmail()   { return get("viewerEmail"); }
    public static String seedPassword()  { return get("seedPassword"); }
    public static String orgId()         { return get("orgId"); }
    public static String releaseId()     { return get("releaseId"); }
    public static String planId()        { return get("planId"); }

  
}
