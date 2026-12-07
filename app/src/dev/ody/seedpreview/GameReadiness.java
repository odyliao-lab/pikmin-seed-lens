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
    ROOT_PROMPT(ActivationCheck.CHECK_ROOT_PROMPT_FOREGROUND),
    LENS_FOREGROUND(ActivationCheck.CHECK_LENS_FOREGROUND),
    SYSTEM_FOREGROUND(ActivationCheck.CHECK_SYSTEM_FOREGROUND),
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
        boolean mismatch = false;
        GameReadiness focus = NOT_FOREGROUND;
        for (String line : output.split("\n")) {
            if (line.trim().isEmpty()) continue;
            if (!line.contains(" u0 com.nianticlabs.pikmin/")) {
                mismatch = true;
                if (line.contains(" u0 com.android.settings/com.nemu.superuser.RequestActivity ")) focus = ROOT_PROMPT;
                else if (focus != ROOT_PROMPT && line.contains(" u0 dev.ody.seedpreview/")) focus = LENS_FOREGROUND;
                else if (focus == NOT_FOREGROUND && (line.contains(" u0 com.android.systemui/")
                        || line.contains(" u0 com.android.settings/") || line.contains(" u0 com.android.permissioncontroller/")
                        || line.contains(" u0 com.google.android.permissioncontroller/"))) focus = SYSTEM_FOREGROUND;
            }
            count++;
        }
        if (mismatch) return focus;
        return count > 0 && count <= 2 ? READY : FOREGROUND_UNAVAILABLE;
    }

    static final class Observation {
        static final int STARTUP_SECONDS = 90;
        private static final String STARTUP_MARKER = "LENS_STARTUP\t";
        final GameReadiness phase;
        final int startupSeconds;

        Observation(GameReadiness phase) { this(phase, -1); }

        private Observation(GameReadiness phase, int startupSeconds) {
            this.phase = phase;
            this.startupSeconds = startupSeconds;
        }

        static Observation fromReply(int exit, String output) {
            GameReadiness phase = classify(exit, output);
            if (phase == STARTING && output.matches(STARTUP_MARKER + "[1-9][0-9]?\n")) {
                int seconds = Integer.parseInt(output.substring(STARTUP_MARKER.length(), output.length() - 1));
                if (seconds <= STARTUP_SECONDS) return new Observation(phase, seconds);
            }
            return new Observation(phase);
        }

        String hint(long elapsedNanos) {
            if (phase == READY) return "";
            if (startupSeconds < 0) return phase.check.message;
            long remaining = startupSeconds - Math.max(0, elapsedNanos) / 1_000_000_000L;
            return remaining > 0 ? "等待遊戲啟動，約剩 " + remaining + " 秒。請留在遊戲內。"
                : "啟動等待已屆滿，正在重新核對遊戲。";
        }
    }
}
