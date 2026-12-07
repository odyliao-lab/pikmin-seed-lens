package dev.ody.seedpreview;

/** Bounded local summary. No clock, process or boot identifiers leave memory. */
final class WaitDiagnostic {
    enum Session { UNKNOWN, SAME, CHANGED }
    private static final int MAX_SECONDS = 3600;
    final int seconds;
    final Session session;

    WaitDiagnostic(long seconds, Session session) {
        this.seconds = (int)Math.min(MAX_SECONDS, Math.max(0, seconds));
        this.session = session;
    }

    String encode() { return seconds + "\t" + session.name() + "\n"; }

    static WaitDiagnostic parse(String stored) {
        if (!stored.matches("[0-9]{1,4}\t(UNKNOWN|SAME|CHANGED)\n")) return null;
        String[] fields = stored.trim().split("\t");
        int seconds = Integer.parseInt(fields[0]);
        return seconds <= MAX_SECONDS ? new WaitDiagnostic(seconds, Session.valueOf(fields[1])) : null;
    }

    String summary() {
        String time = seconds == MAX_SECONDS ? "至少 3600 秒" : "約 " + seconds + " 秒";
        String changes = session == Session.CHANGED ? "觀察到程序更換"
            : session == Session.SAME ? "未觀察到程序更換" : "程序更換情形未確認";
        return "等待觀察" + time + "。 " + changes + "。";
    }
}
