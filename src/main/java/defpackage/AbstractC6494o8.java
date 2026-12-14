package defpackage;

import android.content.SharedPreferences;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: o8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6494o8 {
    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "live";
            case 2:
                return "hunter";
            case 3:
                return "hunter_local";
            case 4:
                return "gemini_tts";
            case 5:
                return "openrouter";
            case 6:
                return "ultra";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "tier_unknown";
            case 2:
                return "not_licensed";
            case 3:
                return "already_on_disk";
            case 4:
                return "downloading";
            case 5:
                return "waiting_for_wifi";
            case 6:
                return "not_supported";
            case 7:
                return "language";
            case 8:
                return "disk_unreadable";
            case 9:
                return "key_not_included";
            case 10:
                return "key_refused";
            case 11:
                return "retry_gap";
            case 12:
                return "no_network";
            case TYPE_UINT32_VALUE:
                return "network_unknown";
            case TYPE_ENUM_VALUE:
                return "data_saver";
            case TYPE_SFIXED32_VALUE:
                return "in_session";
            default:
                throw null;
        }
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static C0432Ed1 d(C0432Ed1 c0432Ed1, String str) {
        return AbstractC2983b13.d(c0432Ed1 + str);
    }

    public static JM1 e(long j, EQ eq) {
        return eq.a(new C8427vM(j));
    }

    public static KT1 f(String str) {
        KT1 kt1 = new KT1();
        kt1.f(str);
        return kt1;
    }

    public static Object g(int i, int i2, C7639sQ c7639sQ) {
        c7639sQ.b0(i);
        c7639sQ.b0(i2);
        return c7639sQ.Q();
    }

    public static Object h(C7639sQ c7639sQ, boolean z, int i, InterfaceC6123mk1 interfaceC6123mk1) {
        c7639sQ.r(z);
        c7639sQ.b0(i);
        return interfaceC6123mk1.getValue();
    }

    public static Object i(C2527Yh1 c2527Yh1, float f, C7639sQ c7639sQ, InterfaceC6123mk1 interfaceC6123mk1) {
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        return interfaceC6123mk1.getValue();
    }

    public static String j(String str, int i) {
        return str + i;
    }

    public static String k(String str, int i, String str2) {
        return str + str2 + i;
    }

    public static String l(StringBuilder sb) {
        return AbstractC5868ln2.s0(sb.toString()).toString();
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static void n(int i, C7639sQ c7639sQ, int i2, MP mp) {
        c7639sQ.l0(Integer.valueOf(i));
        c7639sQ.c(Integer.valueOf(i2), mp);
    }

    public static void o(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(c8322uy1.h() + i);
    }

    public static void p(SharedPreferences sharedPreferences, String str, boolean z) {
        sharedPreferences.edit().putBoolean(str, z).apply();
    }

    public static boolean q(String str, String str2, String str3, String str4, boolean z) {
        return AbstractC5868ln2.x(str4, str + str2 + str3, z);
    }

    public static float r(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static Object s(C2527Yh1 c2527Yh1, float f, C7639sQ c7639sQ, InterfaceC6123mk1 interfaceC6123mk1) {
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        return interfaceC6123mk1.getValue();
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "OFFLINE";
        }
        if (i == 2) {
            return "BUSY";
        }
        if (i == 3) {
            return "SERVER";
        }
        if (i == 4) {
            return "REFUSED";
        }
        throw null;
    }

    public static /* synthetic */ String u(int i) {
        if (i == 1) {
            return "OFFLINE";
        }
        if (i == 2) {
            return "BUSY";
        }
        if (i != 3) {
            return i != 4 ? "null" : "REFUSED";
        }
        return "SERVER";
    }

    public static /* synthetic */ String v(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "CLOCK_SKEW";
        }
        return "FORGED";
    }
}
