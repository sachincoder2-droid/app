package defpackage;

import androidx.compose.foundation.layout.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: tN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC7896tN0 {
    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "st15";
        }
        if (i == 2) {
            return "stuck-uplink";
        }
        if (i == 3) {
            return "setup-unanswered";
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "Couldn't reach the server. Check your internet and try again.";
            case 2:
                return "Our server had a problem. Nothing wrong on your side — try again in a minute.";
            case 3:
                return "Too many attempts. Wait a minute, then try again.";
            case 4:
                return "That email and password don't match an account.";
            case 5:
                return "That email already has an account. Use Login instead.";
            case 6:
                return "That code is expired or already used. Generate a new QR on your PC.";
            case 7:
                return "The server's reply didn't make sense. Try again, or update the app.";
            case 8:
                return "The server refused that. Try again, or contact us from getmaya.online/contact.";
            case 9:
                return "Sign in first, then link this phone.";
            case 10:
                return "That QR doesn't carry a server address. Generate a new one on your PC.";
            case 11:
                return "That QR's server address isn't valid. Generate a new one on your PC.";
            case 12:
                return "That QR points at an unencrypted address, so it was not used.";
            case TYPE_UINT32_VALUE:
                return "That QR points at a server that isn't Maya's, so it was ignored. Only a QR from the Maya app on your PC can link this phone.";
            default:
                throw null;
        }
    }

    public static /* synthetic */ boolean c(int i) {
        if (i == 1) {
            return true;
        }
        if (i == 2 || i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "photo";
        }
        if (i == 2) {
            return "screen";
        }
        if (i == 3) {
            return "file";
        }
        throw null;
    }

    public static int e(int i, int i2, int i3, int i4) {
        return C5748lM.E(i) + i2 + i3 + i4;
    }

    public static C9126xy1 f(int i, H53 h53, C7639sQ c7639sQ) {
        C9126xy1 c9126xy1H = T03.h(Integer.valueOf(i), h53);
        c7639sQ.l0(c9126xy1H);
        return c9126xy1H;
    }

    public static String g(C7639sQ c7639sQ, int i, int i2, C7639sQ c7639sQ2, boolean z) {
        c7639sQ.b0(i);
        String strI = AbstractC5952m63.i(i2, c7639sQ2);
        c7639sQ.r(z);
        return strI;
    }

    public static String h(C2527Yh1 c2527Yh1, float f, C7639sQ c7639sQ, int i, C7639sQ c7639sQ2) {
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        return AbstractC5952m63.i(i, c7639sQ2);
    }

    public static String i(Object obj, JSONObject jSONObject, String str) {
        Gg3.i(obj);
        return AbstractC5868ln2.s0(jSONObject.optString(str)).toString();
    }

    public static JSONObject j(String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, z);
        return jSONObject;
    }

    public static void k(C0724Gy1 c0724Gy1, float f, float f2, float f3, float f4) {
        c0724Gy1.b();
        c0724Gy1.i(f, f2);
        c0724Gy1.g(f3, f4);
    }

    public static void l(String str, String str2, String str3, String str4) {
        AbstractC3806e6.c(str + str2 + str3 + str4);
    }

    public static /* synthetic */ String m(int i) {
        if (i == 1) {
            return "ANNOUNCE";
        }
        if (i == 2) {
            return "ALREADY_LOCKED";
        }
        if (i == 3) {
            return "TOO_SOON";
        }
        if (i == 4) {
            return "OFF";
        }
        throw null;
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "MOVED";
        }
        if (i == 2) {
            return "AT_END";
        }
        if (i == 3) {
            return "NOT_MOVED";
        }
        throw null;
    }

    public static /* synthetic */ String o(int i) {
        if (i == 1) {
            return "MOVED";
        }
        if (i != 2) {
            return i != 3 ? "null" : "NOT_MOVED";
        }
        return "AT_END";
    }

    public static /* synthetic */ String p(int i) {
        if (i == 1) {
            return "OFF";
        }
        if (i != 2) {
            return i != 3 ? "null" : "AUTO";
        }
        return "ASK";
    }

    public static /* synthetic */ String q(int i) {
        if (i == 1) {
            return "NO_TERMUX";
        }
        if (i == 2) {
            return "TERMUX_REFUSED";
        }
        if (i == 3) {
            return "TOO_BIG";
        }
        if (i != 4) {
            return i != 5 ? "null" : "INTERNAL";
        }
        return "NO_SPACE";
    }

    public static /* synthetic */ String r(int i) {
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
                return "ROLL_FIRST";
            case 6:
                return "ILLEGAL";
            case 7:
                return "BAD_HISTORY";
            case 8:
                return "RATED";
            default:
                return "null";
        }
    }
}
