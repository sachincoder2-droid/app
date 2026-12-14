package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class V70 {
    public static final C8289uq0 b = new C8289uq0();
    public static volatile V70 c;
    public final SharedPreferences a;

    public V70(Context context) {
        this.a = context.getSharedPreferences("maya_event_triggers", 0);
    }

    public final int a() {
        return AbstractC9316yf3.i(this.a.getInt("_battery_low_pct", 20), 11, 95);
    }

    public final ArrayList b() {
        C5954m70 c5954m70 = D70.o0;
        ArrayList arrayList = new ArrayList();
        c5954m70.getClass();
        C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
        while (c2974b0.hasNext()) {
            Object next = c2974b0.next();
            D70 d70 = (D70) next;
            if (this.a.getBoolean(d70.O, d70.R)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final boolean c() {
        return this.a.getBoolean("_master", true);
    }

    public final void d(boolean z) {
        AbstractC6494o8.p(this.a, "_master", z);
    }
}
