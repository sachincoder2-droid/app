package defpackage;

import androidx.compose.foundation.layout.d;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class NK {
    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "tag";
        }
        if (i == 2) {
            return "word";
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "ok";
        }
        if (i == 2) {
            return "not_arm64";
        }
        if (i == 3) {
            return "low_ram";
        }
        if (i == 4) {
            return "low_ram_device";
        }
        if (i == 5) {
            return "slow";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "story";
        }
        if (i == 2) {
            return "post";
        }
        if (i == 3) {
            return "reel";
        }
        throw null;
    }

    public static C0724Gy1 d(float f, float f2, float f3, float f4) {
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(f, f2);
        c0724Gy1.h(f3, f4);
        return c0724Gy1;
    }

    public static String e(long j, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat.format(new Date(j));
    }

    public static String f(C2527Yh1 c2527Yh1, float f, C7639sQ c7639sQ, int i, C7639sQ c7639sQ2) {
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
        return AbstractC5952m63.i(i, c7639sQ2);
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String h(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void i(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    public static void j(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        Se3.e(sb.toString());
        throw null;
    }

    public static void k(ArrayList arrayList, int i) {
        arrayList.remove(arrayList.size() - i);
    }

    public static /* synthetic */ String l(int i) {
        if (i == 1) {
            return "OWN";
        }
        if (i == 2) {
            return "BORROWED";
        }
        if (i == 3) {
            return "NONE";
        }
        throw null;
    }

    public static /* synthetic */ String m(int i) {
        switch (i) {
            case 1:
                return "TASK_CAP";
            case 2:
                return "DAY_LIMIT";
            case 3:
                return "WEEK_LIMIT";
            case 4:
                return "PLAN_ENDED";
            case 5:
                return "REFUSED";
            case 6:
                return "DOWN";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "NO_FACE";
            case 2:
                return "MANY_FACES";
            case 3:
                return "TOO_FAR";
            case 4:
                return "TOO_CLOSE";
            case 5:
                return "OFF_CENTRE";
            case 6:
                return "HOLD_POSE";
            case 7:
                return "HOLD_STILL";
            case 8:
                return "WAIT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String o(int i) {
        if (i == 1) {
            return "SAVED";
        }
        if (i != 2) {
            return i != 3 ? "null" : "HISTORY";
        }
        return "MEMORY";
    }

    public static /* synthetic */ String p(int i) {
        if (i == 1) {
            return "CROSSED";
        }
        if (i != 2) {
            return i != 3 ? "null" : "COLLAPSED";
        }
        return "NOT_CROSSED";
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "OFFLINE";
            case 2:
                return "EXPIRED";
            case 3:
                return "CORRUPT";
            case 4:
                return "NOT_OURS";
            case 5:
                return "UNVERIFIED";
            case 6:
                return "NO_SPACE";
            case 7:
                return "CANCELLED";
            case 8:
                return "INSTALLER";
            case 9:
                return "UNKNOWN";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "CONFIGURED";
            case 2:
                return "STARTED";
            case 3:
                return "PAUSED";
            case 4:
                return "STOPPING";
            case 5:
                return "PENDING_START";
            case 6:
                return "PENDING_START_PAUSED";
            case 7:
                return "PENDING_RELEASE";
            case 8:
                return "ERROR";
            case 9:
                return "RELEASED";
            default:
                return "null";
        }
    }
}
