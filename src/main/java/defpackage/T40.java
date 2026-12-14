package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class T40 {
    public static final C6536oI b = new C6536oI(26);
    public static volatile T40 c;
    public final C3208br2 a;

    public T40(Context context) {
        this.a = new C3208br2(new S40(context, this));
    }

    public final R40 a() {
        String string = b().getString("address", "");
        if (string == null) {
            string = "";
        }
        String string2 = AbstractC5868ln2.s0(string).toString();
        String string3 = b().getString("password", "");
        String str = string3 == null ? "" : string3;
        String string4 = b().getString("sender_name", "");
        if (string4 == null) {
            string4 = "";
        }
        String string5 = AbstractC5868ln2.s0(string4).toString();
        String string6 = b().getString("host", "");
        if (string6 == null) {
            string6 = "";
        }
        String string7 = AbstractC5868ln2.s0(string6).toString();
        int i = b().getInt("port", 0);
        String string8 = b().getString("signature", "");
        return new R40(i, string2, str, string5, string7, string8 == null ? "" : string8);
    }

    public final SharedPreferences b() {
        return (SharedPreferences) this.a.getValue();
    }
}
