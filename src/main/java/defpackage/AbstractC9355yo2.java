package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: yo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC9355yo2 {
    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "price";
            case 2:
                return "payment";
            case 3:
                return "install";
            case 4:
                return "setup";
            case 5:
                return "problem";
            case 6:
                return "licence";
            case 7:
                return "refund";
            case 8:
                return "other";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "run";
        }
        if (i == 2) {
            return "job";
        }
        if (i == 3) {
            return "step";
        }
        if (i == 4) {
            return "file";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "kind";
        }
        if (i == 2) {
            return "owner";
        }
        if (i == 3) {
            return "note";
        }
        if (i == 4) {
            return "reply";
        }
        throw null;
    }

    public static int d(int i, String str, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static int e(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static InterfaceC3170bi1 f(C2527Yh1 c2527Yh1, float f, C7639sQ c7639sQ, C2527Yh1 c2527Yh2, float f2) {
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        return d.d(c2527Yh2, f2);
    }

    public static BO1 g(C7639sQ c7639sQ, boolean z, boolean z2) {
        c7639sQ.r(z);
        c7639sQ.r(z2);
        return c7639sQ.v();
    }

    public static C6680op2 h(ArrayList arrayList, C6680op2 c6680op2) {
        arrayList.add(c6680op2);
        return new C6680op2();
    }

    public static Object i(int i, C7639sQ c7639sQ, boolean z) {
        c7639sQ.r(z);
        c7639sQ.b0(i);
        return c7639sQ.Q();
    }

    public static void j(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(new C3475cr2(i, i2, i3));
    }

    public static void k(int i, EnumC6948pp2 enumC6948pp2, long j, C6680op2 c6680op2) {
        c6680op2.a(new C9076xm(i, enumC6948pp2, j));
    }

    public static void l(C7639sQ c7639sQ, boolean z, boolean z2, boolean z3) {
        c7639sQ.r(z);
        c7639sQ.r(z2);
        c7639sQ.r(z3);
    }

    public static /* synthetic */ void m(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void n(String str, int i, String str2, StringBuilder sb) {
        sb.append(str + i + str2);
    }

    public static /* synthetic */ String o(int i) {
        if (i == 1) {
            return "RUNNING";
        }
        if (i == 2) {
            return "BACKGROUND";
        }
        if (i == 3) {
            return "DONE";
        }
        if (i == 4) {
            return "STOPPED";
        }
        if (i == 5) {
            return "LOST";
        }
        throw null;
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "OFFLINE";
            case 2:
                return "NO_RELEASE";
            case 3:
                return "DOWNLOAD";
            case 4:
                return "NO_SPACE";
            case 5:
                return "NO_DOWNLOADER";
            case 6:
                return "INSTALLER";
            case 7:
                return "CANCELLED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "PRICE";
            case 2:
                return "PAYMENT";
            case 3:
                return "INSTALL";
            case 4:
                return "SETUP";
            case 5:
                return "PROBLEM";
            case 6:
                return "LICENCE";
            case 7:
                return "REFUND";
            case 8:
                return "OTHER";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String r(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "REALTIME";
        }
        return "UPTIME";
    }

    public static /* synthetic */ String s(int i) {
        return i != 1 ? "null" : "TAP_TOO_SHORT";
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "SERVER";
            case 3:
                return "FOLLOWER";
            case 4:
                return "LOOP";
            case 5:
                return "NOHUP";
            case 6:
                return "BACKGROUNDED";
            default:
                return "null";
        }
    }
}
