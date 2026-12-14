package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class EF2 {
    public static volatile HF2 a = new HF2();
    public static volatile JF2 b = JF2.SERVER;

    public static void a(Context context, JSONObject jSONObject) {
        String str = "server";
        if (jSONObject == null) {
            return;
        }
        HF2 hf2D = AbstractC5550kc3.d(jSONObject);
        boolean z = !hf2D.equals(a);
        a = hf2D;
        try {
            context.getApplicationContext().getSharedPreferences("maya_turn_remote", 0).edit().putString("server", AbstractC5550kc3.c(hf2D).toString()).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                File file = AbstractC3806e6.a;
                HF2 hf2B = b();
                if (b != JF2.SERVER) {
                    str = "local_" + b.O;
                }
                AbstractC3806e6.c("TURN remote " + AbstractC5550kc3.b(hf2B, str));
            } catch (Throwable unused2) {
            }
        }
    }

    public static HF2 b() {
        return (HF2) b.P.k(a);
    }

    public static void c(Context context) {
        Object nu1;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_turn_remote", 0);
        JF2 jf2 = null;
        try {
            String string = sharedPreferences.getString("server", null);
            if (string != null) {
                a = AbstractC5550kc3.d(new JSONObject(string));
            }
        } catch (Throwable unused) {
        }
        JF2 jf3 = JF2.SERVER;
        try {
            nu1 = sharedPreferences.getString("local", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        for (JF2 jf4 : JF2.values()) {
            if (AbstractC2894ag3.b(jf4.O, str)) {
                jf2 = jf4;
                break;
            }
        }
        if (jf2 == null) {
            jf2 = JF2.SERVER;
        }
        b = jf2;
    }
}
