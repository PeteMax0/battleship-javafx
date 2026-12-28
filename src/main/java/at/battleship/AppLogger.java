package at.battleship;

import java.util.logging.Logger;

/**
 * Central access point for application log messages.
 *
 * Other classes should use this logger for useful events and problems.
 * Keep game rules and user-facing messages out of this class.
 */
public final class AppLogger {

    private static final Logger LOGGER =
            Logger.getLogger("at.battleship");

    private AppLogger() {
        // Utility class; do not create instances.
    }

    /**
     * Returns the shared application logger.
     *
     * @return shared Java logger
     */
    public static Logger getLogger() {
        return LOGGER;
    }
}
