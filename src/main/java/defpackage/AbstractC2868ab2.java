package defpackage;

/* JADX INFO: renamed from: ab2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2868ab2 {
    public static StringBuilder a(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder b(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder c(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static StringBuilder d(String str, String str2, String str3, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ String e(int i) {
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
                return "BAD_SEATS";
            case 6:
                return "BAD_HISTORY";
            case 7:
                return "RATED";
            case 8:
                return "BAD_ROLL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String f(int i) {
        if (i == 1) {
            return "NO_SERVICE";
        }
        if (i == 2) {
            return "NOT_INSTALLED";
        }
        if (i == 3) {
            return "BLOCKED_BY_OS";
        }
        if (i == 4) {
            return "LAYOUT_UNKNOWN";
        }
        if (i == 5) {
            return "READY";
        }
        throw null;
    }

    public static /* synthetic */ String g(int i) {
        if (i == 1) {
            return "PENDING";
        }
        if (i == 2) {
            return "RUNNING";
        }
        if (i == 3) {
            return "DONE";
        }
        if (i == 4) {
            return "FAILED";
        }
        throw null;
    }

    public static /* synthetic */ String h(int i) {
        if (i == 1) {
            return "ANYTHING";
        }
        if (i != 2) {
            return i != 3 ? "null" : "TOPIC";
        }
        return "SELF";
    }

    public static /* synthetic */ String i(int i) {
        switch (i) {
            case 1:
                return "CONFIRMED";
            case 2:
                return "FORM_GONE";
            case 3:
                return "NEXT_STEP";
            case 4:
                return "ERROR_SHOWN";
            case 5:
                return "CHANGED_UNCLEAR";
            case 6:
                return "NO_CHANGE";
            case 7:
                return "UNREADABLE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String j(int i) {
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
                return "BAD_SEATS";
            case 6:
                return "BAD_HISTORY";
            case 7:
                return "RATED";
            case 8:
                return "BAD_ROLL";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String k(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "KALDI_FBANK";
        }
        return "BY_SHAPE";
    }
}
