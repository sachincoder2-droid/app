package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class LV1 {
    public static final LV1 a = new LV1();
    public static final IV1 b = new IV1();
    public static volatile boolean c;

    public final void a(Context context) {
        if (c) {
            return;
        }
        synchronized (this) {
            if (c) {
                return;
            }
            try {
                b.a(System.currentTimeMillis(), context.getApplicationContext().getSharedPreferences("maya_ring_registry", 0).getString("rows", null));
            } catch (Throwable unused) {
            }
            c = true;
        }
    }

    public final void b(Context context, String str, String str2) {
        String strQ;
        a(context);
        IV1 iv1 = b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (iv1) {
            if (str.length() != 0) {
                iv1.c.remove(str);
                iv1.c.put(str, new HV1(jCurrentTimeMillis, str2));
                iv1.b(jCurrentTimeMillis);
            }
        }
        try {
            SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_ring_registry", 0).edit();
            synchronized (iv1) {
                strQ = AbstractC6552oM.Q(iv1.c.entrySet(), ";", null, null, FI1.s0, 30);
            }
            editorEdit.putString("rows", strQ).apply();
        } catch (Throwable unused) {
        }
    }

    public final String c(Context context, String str) {
        String str2;
        a(context);
        IV1 iv1 = b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (iv1) {
            iv1.b(jCurrentTimeMillis);
            HV1 hv1 = (HV1) iv1.c.get(str);
            str2 = hv1 != null ? hv1.a : null;
        }
        return str2;
    }
}
