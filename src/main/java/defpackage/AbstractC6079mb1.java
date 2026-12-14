package defpackage;

import com.google.crypto.tink.shaded.protobuf.CodedOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6079mb1 {
    public static /* synthetic */ boolean a(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            case 6:
            case 7:
                return false;
            default:
                throw null;
        }
    }

    public static int b(int i, int i2, int i3, int i4) {
        return CodedOutputStream.computeUInt32SizeNoTag(i) + i2 + i3 + i4;
    }

    public static String c(int i, String str, String str2, String str3) {
        return str + i + str2 + str3;
    }

    public static String d(long j, String str) {
        return str + j;
    }

    public static String e(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String f(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String g(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder h(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder i(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static JSONObject j(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        return jSONObject;
    }

    public static void k(String str, boolean z) {
        AbstractC3806e6.c(str + z);
    }

    public static /* synthetic */ String l(int i) {
        if (i == 1) {
            return "PLAIN";
        }
        if (i == 2) {
            return "PLAIN_DEVANAGARI";
        }
        if (i == 3) {
            return "HUNTER";
        }
        if (i == 4) {
            return "FREE";
        }
        throw null;
    }

    public static /* synthetic */ String m(int i) {
        if (i == 1) {
            return "NOT_ARM64";
        }
        if (i == 2) {
            return "LOW_RAM";
        }
        if (i == 3) {
            return "LIBRARY";
        }
        throw null;
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "NOT_ARM64";
        }
        if (i != 2) {
            return i != 3 ? "null" : "LIBRARY";
        }
        return "LOW_RAM";
    }

    public static /* synthetic */ String o(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "DAMAGED";
        }
        return "INCOMPLETE";
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "KEY";
            case 2:
                return "CREDITS";
            case 3:
                return "RATE";
            case 4:
                return "MODEL";
            case 5:
                return "SERVER";
            case 6:
                return "TIMEOUT";
            case 7:
                return "NETWORK";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String q(int i) {
        if (i == 1) {
            return "THINKING";
        }
        if (i != 2) {
            return i != 3 ? "null" : "SPEAKING";
        }
        return "TOOLS";
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }
}
