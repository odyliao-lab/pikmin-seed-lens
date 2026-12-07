package dev.ody.seedpreview;

/** Classifies the existing read-only readiness check. Only READY permits continuation. */
enum GameReadiness {
    READY(null),
    NO_PROCESS(ActivationCheck.CHECK_WAIT_GAME),
    SESSION_CHANGED(ActivationCheck.CHECK_GAME_SESSION_CHANGED),
    STARTING(ActivationCheck.CHECK_WAIT_STARTUP),
    INITIALIZING(ActivationCheck.CHECK_GAME_INITIALIZING),
    FOREGROUND_UNAVAILABLE(ActivationCheck.CHECK_FOREGROUND_UNAVAILABLE),
    NOT_FOREGROUND(ActivationCheck.CHECK_FOREGROUND_NOT_GAME),
    QUERY_FAILED(ActivationCheck.CHECK_GAME_QUERY_FAILED);

    final ActivationCheck check;

    GameReadiness(ActivationCheck check) {
        this.check = check;
    }

    static GameReadiness classify(int exit, String output) {
        switch (exit) {
            case 0: break;
            case 3: return NO_PROCESS;
            case 6: return SESSION_CHANGED;
            case 8: return STARTING;
            case 9: return INITIALIZING;
            case 11: return FOREGROUND_UNAVAILABLE;
            default: return QUERY_FAILED;
        }
        int count = 0;
        for (String line : output.split("\n")) {
            if (line.trim().isEmpty()) continue;
            if (!line.contains(" u0 com.nianticlabs.pikmin/")) return NOT_FOREGROUND;
            count++;
        }
        return count > 0 && count <= 2 ? READY : FOREGROUND_UNAVAILABLE;
    }
}
