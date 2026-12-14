package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: Mu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1329Mu {
    public static C1703Qj1 a(C7639sQ c7639sQ) {
        C1703Qj1 c1703Qj1 = new C1703Qj1();
        c7639sQ.l0(c1703Qj1);
        return c1703Qj1;
    }

    public static C9126xy1 b(boolean z, H53 h53, C7639sQ c7639sQ) {
        C9126xy1 c9126xy1H = T03.h(Boolean.valueOf(z), h53);
        c7639sQ.l0(c9126xy1H);
        return c9126xy1H;
    }

    public static C0724Gy1 c(float f, float f2) {
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(f, f2);
        return c0724Gy1;
    }

    public static Object d(ArrayList arrayList, int i) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String e(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String f(long j, String str) {
        return j + str;
    }

    public static String g(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String j(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder k(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder l(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static /* synthetic */ String m(int i) {
        switch (i) {
            case 1:
                return "INITIALIZED";
            case 2:
                return "PENDING_OPEN";
            case 3:
                return "OPENING";
            case 4:
                return "OPENED";
            case 5:
                return "CONFIGURED";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING";
            case 8:
                return "RELEASING";
            case 9:
                return "RELEASED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "NO_ROOM";
            case 2:
                return "NOT_IN_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "NOT_YOUR_TURN";
            case 5:
                return "STRIKER_ON_COIN";
            case 6:
                return "BAD_SHOT";
            case 7:
                return "BAD_HISTORY";
            case 8:
                return "RATED";
            case 9:
                return "PHYSICS_OLDER";
            case 10:
                return "PHYSICS_NEWER";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 1:
                return "OK";
            case 2:
                return "EMPTY";
            case 3:
                return "TOO_LONG";
            case 4:
                return "BAD_CHARACTERS";
            case 5:
                return "NOT_FRIENDS";
            case 6:
                return "BLOCKED";
            case 7:
                return "ASK_FIRST";
            case 8:
                return "ASKED";
            case 9:
                return "DECLINED";
            case 10:
                return "ROOM_CLOSED";
            case 11:
                return "RANDOM_GROUP";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "INITIALIZED";
            case 2:
                return "PENDING_OPEN";
            case 3:
                return "OPENING";
            case 4:
                return "OPENED";
            case 5:
                return "CONFIGURED";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING";
            case 8:
                return "RELEASING";
            case 9:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "NO_ROOM";
            case 2:
                return "NOT_IN_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "NOT_YOUR_TURN";
            case 5:
                return "ILLEGAL";
            case 6:
                return "BAD_HISTORY";
            case 7:
                return "RATED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String r(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "TOO_BIG";
        }
        return "NO_PROGRESS";
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "UNINITIALIZED";
            case 2:
                return "INITIALIZED";
            case 3:
                return "GET_SURFACE";
            case 4:
                return "OPENING";
            case 5:
                return "OPENED";
            case 6:
                return "CLOSED";
            case 7:
                return "RELEASING";
            case 8:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "NO_ROOM";
            case 2:
                return "NOT_IN_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "NOT_YOUR_TURN";
            case 5:
                return "STRIKER_ON_COIN";
            case 6:
                return "BAD_SHOT";
            case 7:
                return "BAD_HISTORY";
            case 8:
                return "RATED";
            case 9:
                return "PHYSICS_OLDER";
            case 10:
                return "PHYSICS_NEWER";
            default:
                return "null";
        }
    }
}
