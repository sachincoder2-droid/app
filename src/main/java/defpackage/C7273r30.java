package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: r30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7273r30 {
    public static final Rg3 c = new Rg3(25);
    public static volatile C7273r30 d;
    public final Context a;
    public final SharedPreferences b;

    public C7273r30(Context context) {
        this.a = context;
        this.b = context.getSharedPreferences("maya_driving_mode", 0);
    }

    public final boolean a() {
        int i;
        SharedPreferences sharedPreferences = this.b;
        boolean z = sharedPreferences.getBoolean("on", false);
        long j = sharedPreferences.getLong("since", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            i = 1;
        } else if (j <= 0 || j > jCurrentTimeMillis) {
            i = 3;
        } else {
            i = jCurrentTimeMillis - j >= 3600000 ? 4 : 2;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return false;
        }
        if (iC != 1) {
            if (iC != 2) {
                if (iC != 3) {
                    throw new C6288nN();
                }
                b(false);
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.t((jCurrentTimeMillis - j) / 60000, "DRIVING switched itself off after ", " min (limit 60)");
                try {
                    F53.b(this.a);
                    return false;
                } catch (Throwable unused) {
                    return false;
                }
            }
            sharedPreferences.edit().putLong("since", jCurrentTimeMillis).apply();
        }
        return true;
    }

    public final void b(boolean z) {
        SharedPreferences sharedPreferences = this.b;
        SharedPreferences.Editor editorPutBoolean = sharedPreferences.edit().putBoolean("on", z);
        if (z) {
            editorPutBoolean.putLong("since", System.currentTimeMillis());
            Set<String> setKeySet = sharedPreferences.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (AbstractC8011tn2.u((String) obj, "sms_", false)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                editorPutBoolean.remove((String) it.next());
            }
        } else {
            editorPutBoolean.remove("since");
        }
        editorPutBoolean.apply();
    }

    public final void c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() > 320) {
            string = AbstractC5868ln2.u0(AbstractC5868ln2.p0(320, string)).toString();
        }
        int length = string.length();
        SharedPreferences sharedPreferences = this.b;
        if (length == 0) {
            sharedPreferences.edit().remove("template").apply();
        } else {
            sharedPreferences.edit().putString("template", string).apply();
        }
    }

    public final String d() {
        String str = null;
        String string = this.b.getString("template", null);
        if (string != null && (!AbstractC8011tn2.o(string))) {
            str = string;
        }
        return str == null ? "{name} abhi drive kar rahe hain, isliye call nahi utha paye. Free hote hi call back karenge. - Maya (auto reply)" : str;
    }
}
