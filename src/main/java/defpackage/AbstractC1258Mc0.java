package defpackage;

/* JADX INFO: renamed from: Mc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1258Mc0 {
    public static final boolean a(int i) {
        return i == 3 || i == 4 || i == 5 || i == 6;
    }

    public static final boolean b(int i) {
        return i != 1;
    }

    public static /* synthetic */ String c(int i) {
        switch (i) {
            case 1:
                return "ongoing";
            case 2:
                return "checkmate";
            case 3:
                return "stalemate";
            case 4:
                return "fifty";
            case 5:
                return "repetition";
            case 6:
                return "material";
            case 7:
                return "resigned";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String d(int i) {
        switch (i) {
            case 1:
                return "-";
            case 2:
                return "hurt";
            case 3:
                return "relief";
            case 4:
                return "happy";
            case 5:
                return "with_him";
            case 6:
                return "missing";
            case 7:
                return "night";
            default:
                throw null;
        }
    }

    public static /* synthetic */ boolean e(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ String f(int i) {
        switch (i) {
            case 1:
                return "paid";
            case 2:
                return "not_gated";
            case 3:
                return "no_words";
            case 4:
                return "not_paid";
            case 5:
                return "search_asked";
            case 6:
                return "sleep_asked";
            case 7:
                return "app_ending";
            case 8:
                return "noise";
            case 9:
                return "refused";
            default:
                throw null;
        }
    }

    public static int g(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static String h(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String i(String str, int i, String str2, String str3, String str4) {
        return str + str2 + i + str3 + str4;
    }

    public static String j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String k(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static void l(int i, JN jn, C7639sQ c7639sQ, boolean z) {
        jn.j(c7639sQ, Integer.valueOf(i));
        c7639sQ.r(z);
    }

    public static void m(String str, Throwable th) {
        AbstractC3806e6.c(str.concat(th.getClass().getSimpleName()));
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "PHONE_OFFLINE";
            case 2:
                return "OUR_SERVER";
            case 3:
                return "UNREACHED";
            case 4:
                return "MAYBE_VPN";
            case 5:
                return "APP_BLOCKED";
            case 6:
                return "BUSY";
            case 7:
                return "REFUSED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String o(int i) {
        if (i == 1) {
            return "TWO_DAYS";
        }
        if (i == 2) {
            return "TOMORROW";
        }
        if (i == 3) {
            return "TODAY";
        }
        throw null;
    }

    public static /* synthetic */ String p(int i) {
        if (i == 1) {
            return "PLAIN";
        }
        if (i == 2) {
            return "PLAYBOOK";
        }
        if (i == 3) {
            return "TERMUX";
        }
        throw null;
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "ONGOING";
            case 2:
                return "CHECKMATE";
            case 3:
                return "STALEMATE";
            case 4:
                return "DRAW_FIFTY";
            case 5:
                return "DRAW_REPETITION";
            case 6:
                return "DRAW_MATERIAL";
            case 7:
                return "RESIGNED";
            default:
                return "null";
        }
    }
}
