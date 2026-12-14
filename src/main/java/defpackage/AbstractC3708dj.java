package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: dj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3708dj {
    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "offline";
            case 2:
                return "no_model";
            case 3:
                return "timeout";
            case 4:
                return "failed";
            case 5:
                return "empty";
            case 6:
                return "refused";
            case 7:
                return "unsafe";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "backchannel";
        }
        if (i == 2) {
            return "stop";
        }
        if (i == 3) {
            return "question";
        }
        if (i == 4) {
            return "other";
        }
        if (i == 5) {
            return "empty";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        switch (i) {
            case 1:
                return "none";
            case 2:
                return "wait";
            case 3:
                return "on";
            case 4:
                return "retry";
            case 5:
                return "refused";
            case 6:
                return "timeout";
            case 7:
                return "changed_away";
            case 8:
                return "flapping";
            case 9:
                return "left";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String d(int i) {
        switch (i) {
            case 1:
                return "taken";
            case 2:
                return "kill_switch";
            case 3:
                return "not_media_mode";
            case 4:
                return "switch_off";
            case 5:
                return "old_android";
            case 6:
                return "echo_probe";
            case 7:
                return "no_bt_voice_device";
            case 8:
                return "call_up";
            case 9:
                return "comm_pause";
            case 10:
                return "remembered_failure";
            case 11:
                return "gave_up_this_session";
            default:
                throw null;
        }
    }

    public static int e(String str, int i, StringBuilder sb, int i2, int i3) {
        sb.append(str.charAt(i));
        return i2 + i3;
    }

    public static C6288nN f(int i, C7639sQ c7639sQ, boolean z) {
        c7639sQ.b0(i);
        c7639sQ.r(z);
        return new C6288nN();
    }

    public static C0724Gy1 g(float f, float f2, float f3, float f4) {
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(f, f2);
        c0724Gy1.g(f3, f4);
        return c0724Gy1;
    }

    public static C2628Zg2 h(C7639sQ c7639sQ) {
        C2628Zg2 c2628Zg2 = new C2628Zg2();
        c7639sQ.l0(c2628Zg2);
        return c2628Zg2;
    }

    public static String i(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String j(String str, String str2) {
        return str + str2;
    }

    public static String k(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String l(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String m(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static HashMap n(Class cls, C2905aj c2905aj) {
        HashMap map = new HashMap();
        map.put(cls, c2905aj);
        return map;
    }

    public static Map o(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void p(C7398rW2 c7398rW2, long j) {
        c7398rW2.t().k();
        c7398rW2.W(j);
    }

    public static void q(StringBuilder sb, ArrayList arrayList, int i) {
        arrayList.add(sb.toString());
        sb.setLength(i);
    }

    public static /* synthetic */ String r(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i == 2) {
            return "PAUSE";
        }
        if (i == 3) {
            return "COMMIT";
        }
        if (i == 4) {
            return "RESUME";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i) {
        if (i == 1) {
            return "PRIMARY";
        }
        if (i == 2) {
            return "BACKUP";
        }
        if (i != 3) {
            return i != 4 ? "null" : "UNREADABLE";
        }
        return "NONE";
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "DISABLED";
        }
        if (i == 2) {
            return "DATA_SAVER";
        }
        if (i == 3) {
            return "OFFLINE";
        }
        if (i != 4) {
            return i != 5 ? "null" : "NO_SPACE";
        }
        return "TOO_SOON";
    }

    public static /* synthetic */ String u(int i) {
        if (i == 1) {
            return "SUSPEND";
        }
        if (i != 2) {
            return i != 3 ? "null" : "DROP_LATEST";
        }
        return "DROP_OLDEST";
    }
}
