package defpackage;

/* JADX INFO: renamed from: qD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC7055qD2 {
    public static /* synthetic */ String A(int i) {
        if (i == 1) {
            return "NOT_INITIALIZED";
        }
        if (i == 2) {
            return "INITIALIZING";
        }
        if (i == 3) {
            return "PENDING_RELEASE";
        }
        if (i != 4) {
            return i != 5 ? "null" : "RELEASED";
        }
        return "READY";
    }

    public static /* synthetic */ String B(int i) {
        if (i == 1) {
            return "LIKELY_MINOR";
        }
        if (i != 2) {
            return i != 3 ? "null" : "UNKNOWN";
        }
        return "LIKELY_ADULT";
    }

    public static final boolean a(int i) {
        return i == 4 || i == 5;
    }

    public static /* synthetic */ boolean b(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            case 5:
                return false;
            case 6:
            case 7:
                return true;
            case 8:
            case 9:
                return false;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "out";
        }
        if (i == 2) {
            return "in";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        switch (i) {
            case 1:
                return "preparing";
            case 2:
                return "uploading";
            case 3:
                return "offering";
            case 4:
                return "offered";
            case 5:
                return "delivered";
            case 6:
                return "waiting_data_saver";
            case 7:
                return "downloading";
            case 8:
                return "saved";
            case 9:
                return "failed";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String e(int i) {
        if (i == 1) {
            return "NSE/BSE";
        }
        if (i == 2) {
            return "US markets";
        }
        if (i == 3) {
            return "crypto";
        }
        if (i == 4) {
            return "forex";
        }
        throw null;
    }

    public static /* synthetic */ boolean f(int i) {
        switch (i) {
            case 1:
            case 2:
                return true;
            case 3:
            case 4:
            case 5:
            case 6:
                return false;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String g(int i) {
        if (i == 1) {
            return "own";
        }
        if (i == 2) {
            return "older";
        }
        if (i == 3) {
            return "none";
        }
        throw null;
    }

    public static int h(double d, int i, int i2) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static int i(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static DQ j(C3639dU c3639dU, C7639sQ c7639sQ) {
        DQ dq = new DQ(c3639dU);
        c7639sQ.l0(dq);
        return dq;
    }

    public static String k(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static /* synthetic */ String l(int i) {
        switch (i) {
            case 1:
                return "RETRY";
            case 2:
                return "SPELLED";
            case 3:
                return "NAMES_CHAT";
            case 4:
                return "HER_NAME";
            case 5:
                return "OTHER";
            case 6:
                return "DICTATED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String m(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i == 2) {
            return "NOT_DELIVERED";
        }
        if (i == 3) {
            return "WRONG";
        }
        throw null;
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "NEW";
        }
        if (i == 2) {
            return "SAME";
        }
        if (i == 3) {
            return "TIMEOUT";
        }
        if (i == 4) {
            return "OFF";
        }
        if (i == 5) {
            return "NONE";
        }
        throw null;
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 1:
                return "NOT_LICENSED";
            case 2:
                return "SUSPENDED";
            case 3:
                return "NOT_CONFIGURED";
            case 4:
                return "CLOCK_SKEW";
            case 5:
                return "RULES_UNUSABLE";
            case 6:
                return "REJECTED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "UNREACHABLE";
            case 2:
                return "SERVER";
            case 3:
                return "NO_SPACE";
            case 4:
                return "CORRUPT";
            case 5:
                return "NOT_ALLOWED";
            case 6:
                return "CANCELLED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "KEY";
            case 2:
                return "QUOTA";
            case 3:
                return "BUSY";
            case 4:
                return "SCRIPT";
            case 5:
                return "REQUEST";
            case 6:
                return "SERVER";
            case 7:
                return "NETWORK";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String r(int i) {
        if (i == 1) {
            return "IDENTIFIED";
        }
        if (i == 2) {
            return "HELD";
        }
        if (i == 3) {
            return "NOT_ENROLLED";
        }
        if (i == 4) {
            return "UNSURE";
        }
        if (i == 5) {
            return "UNAVAILABLE";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "ALLOWED_UNLOCKED";
            case 2:
                return "ALLOWED_VOICE";
            case 3:
                return "ALLOWED_FACE";
            case 4:
                return "ALLOWED_OPEN";
            case 5:
                return "REFUSED_WRONG_VOICE";
            case 6:
                return "REFUSED_NO_MATCH";
            case 7:
                return "REFUSED_LOCKED";
            case 8:
                return "REFUSED_GOD_MODE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "DROPPED";
        }
        if (i == 2) {
            return "REFUSED";
        }
        if (i != 3) {
            return i != 4 ? "null" : "UNREACHABLE";
        }
        return "EXHAUSTED";
    }

    public static /* synthetic */ String u(int i) {
        switch (i) {
            case 1:
                return "KEY";
            case 2:
                return "QUOTA";
            case 3:
                return "BUSY";
            case 4:
                return "SCRIPT";
            case 5:
                return "REQUEST";
            case 6:
                return "SERVER";
            case 7:
                return "NETWORK";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String v(int i) {
        if (i == 1) {
            return "IDENTIFIED";
        }
        if (i == 2) {
            return "HELD";
        }
        if (i == 3) {
            return "NOT_ENROLLED";
        }
        if (i != 4) {
            return i != 5 ? "null" : "UNAVAILABLE";
        }
        return "UNSURE";
    }

    public static /* synthetic */ String w(int i) {
        switch (i) {
            case 1:
                return "RETRY";
            case 2:
                return "SPELLED";
            case 3:
                return "NAMES_CHAT";
            case 4:
                return "HER_NAME";
            case 5:
                return "OTHER";
            case 6:
                return "DICTATED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String x(int i) {
        switch (i) {
            case 1:
                return "NOT_LICENSED";
            case 2:
                return "SUSPENDED";
            case 3:
                return "NOT_CONFIGURED";
            case 4:
                return "CLOCK_SKEW";
            case 5:
                return "RULES_UNUSABLE";
            case 6:
                return "REJECTED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String y(int i) {
        if (i == 1) {
            return "OFFLINE";
        }
        if (i != 2) {
            return i != 3 ? "null" : "SERVER";
        }
        return "BUSY";
    }

    public static /* synthetic */ String z(int i) {
        switch (i) {
            case 1:
                return "UNREACHABLE";
            case 2:
                return "SERVER";
            case 3:
                return "NO_SPACE";
            case 4:
                return "CORRUPT";
            case 5:
                return "NOT_ALLOWED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }
}
