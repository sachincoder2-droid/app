package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: au1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2951au1 {
    public static final int a = 1;

    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "openai/gpt-audio-mini";
        }
        if (i == 2) {
            return "openai/gpt-audio";
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "clean";
        }
        if (i == 2) {
            return "aec3_overlap";
        }
        if (i == 3) {
            return "refused";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "brain";
        }
        if (i == 2) {
            return "subagent";
        }
        if (i == 3) {
            return "eyes";
        }
        if (i == 4) {
            return "autoreply";
        }
        if (i == 5) {
            return "code";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "held";
        }
        if (i == 2) {
            return "ended";
        }
        if (i == 3) {
            return "none";
        }
        throw null;
    }

    public static Object e(int i, C7639sQ c7639sQ) {
        c7639sQ.u();
        c7639sQ.b0(i);
        return c7639sQ.Q();
    }

    public static String f(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String g(String str, String str2, String str3) {
        return Pattern.compile(str).matcher(str2).replaceAll(str3);
    }

    public static void h(long j, String str, StringBuilder sb) {
        sb.append((Object) C8427vM.i(j));
        sb.append(str);
    }

    public static void i(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str + str2 + str3);
    }

    public static /* synthetic */ String j(int i) {
        if (i == 1) {
            return "OK";
        }
        if (i == 2) {
            return "SOFT_DRIFT";
        }
        if (i == 3) {
            return "EXPLICIT";
        }
        if (i == 4) {
            return "MINOR_RISK";
        }
        throw null;
    }

    public static /* synthetic */ String k(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "RECEIVE_OFF";
            case 3:
                return "API_TOO_OLD";
            case 4:
                return "P2P_UNSUPPORTED";
            case 5:
                return "NOTIFICATIONS_OFF";
            case 6:
                return "VERSION";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String l(int i) {
        switch (i) {
            case 1:
                return "INITIALIZING";
            case 2:
                return "IDLING";
            case 3:
                return "DISABLED";
            case 4:
                return "ENABLED";
            case 5:
                return "ERROR_ENCODER";
            case 6:
                return "ERROR_SOURCE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String m(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "RECEIVE_OFF";
            case 3:
                return "API_TOO_OLD";
            case 4:
                return "P2P_UNSUPPORTED";
            case 5:
                return "NOTIFICATIONS_OFF";
            case 6:
                return "VERSION";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "NOT_SEALED";
            case 2:
                return "UNSUPPORTED";
            case 3:
                return "WRONG_FILE";
            case 4:
                return "AUTH";
            case 5:
                return "DAMAGED";
            case 6:
                return "SINK";
            case 7:
                return "IO";
            case 8:
                return "BAD_KEY";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 1:
                return "OFF";
            case 2:
                return "NOT_LICENSED";
            case 3:
                return "SWITCHED_OFF";
            case 4:
                return "NOT_YET";
            case 5:
                return "CONNECTING";
            case 6:
                return "ONLINE";
            case 7:
                return "WAITING";
            case 8:
                return "REPLACED";
            case 9:
                return "REFUSED";
            default:
                return "null";
        }
    }
}
