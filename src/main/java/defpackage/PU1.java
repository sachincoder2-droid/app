package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class PU1 {
    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "fastest";
        }
        if (i == 2) {
            return "default";
        }
        throw null;
    }

    public static int b(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static String c(C7639sQ c7639sQ, int i, int i2, C7639sQ c7639sQ2, boolean z) {
        c7639sQ.b0(i);
        String strI = AbstractC5952m63.i(i2, c7639sQ2);
        c7639sQ.r(z);
        return strI;
    }

    public static String d(C2527Yh1 c2527Yh1, float f, C7639sQ c7639sQ, int i, C7639sQ c7639sQ2) {
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        return AbstractC5952m63.i(i, c7639sQ2);
    }

    public static String e(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static void f(String str, String str2) {
        AbstractC3806e6.c(str + str2);
    }

    public static void g(String str, String str2, String str3, InterfaceC0139Bi0 interfaceC0139Bi0) {
        interfaceC0139Bi0.k(str + str2 + str3);
    }

    public static void h(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static /* synthetic */ String i(int i) {
        if (i == 1) {
            return "LIVE";
        }
        if (i == 2) {
            return "DIRECT";
        }
        if (i == 3) {
            return "FRONT";
        }
        if (i == 4) {
            return "DEFER";
        }
        throw null;
    }

    public static /* synthetic */ String j(int i) {
        if (i == 1) {
            return "EMPTY";
        }
        if (i == 2) {
            return "ONLY_CHOSEN";
        }
        if (i == 3) {
            return "OTHERS";
        }
        throw null;
    }

    public static /* synthetic */ String k(int i) {
        if (i == 1) {
            return "SHOT";
        }
        if (i == 2) {
            return "TIMEOUT";
        }
        if (i != 3) {
            return i != 4 ? "null" : "CANCELLED";
        }
        return "FAILED";
    }

    public static /* synthetic */ String l(int i) {
        if (i == 1) {
            return "INVITE_ACCEPTED";
        }
        if (i != 2) {
            return i != 3 ? "null" : "LOBBY_STARTED";
        }
        return "MATCHED";
    }

    public static /* synthetic */ String m(int i) {
        switch (i) {
            case 1:
                return "OTHER_ROOM";
            case 2:
                return "NO_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "OUT_OF_ORDER";
            case 5:
                return "WRONG_SEAT";
            case 6:
                return "ILLEGAL";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i != 2) {
            return i != 3 ? "null" : "INTERRUPTED";
        }
        return "MISSED";
    }
}
