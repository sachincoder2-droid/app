package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class Ei3 {
    public static C4063f33 k;
    public static final C6741p33 l;
    public final String a;
    public final String b;
    public final Ai3 c;
    public final C3933ea2 d;
    public final C8795wi3 e;
    public final C8795wi3 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        l = new C6741p33(objArr, 0);
    }

    public Ei3(Context context, C3933ea2 c3933ea2, Bi3 bi3, String str) {
        this.a = context.getPackageName();
        this.b = AbstractC3343cN.a(context);
        this.d = c3933ea2;
        this.c = bi3;
        Ki3.a0();
        this.g = str;
        LW1 lw1C = LW1.C();
        CallableC7481rp0 callableC7481rp0 = new CallableC7481rp0(this, 3);
        lw1C.getClass();
        this.e = LW1.K(callableC7481rp0);
        LW1 lw1C2 = LW1.C();
        Objects.requireNonNull(c3933ea2);
        CallableC2879ad3 callableC2879ad3 = new CallableC2879ad3(c3933ea2, 2);
        lw1C2.getClass();
        this.f = LW1.K(callableC2879ad3);
        C6741p33 c6741p33 = l;
        this.h = c6741p33.containsKey(str) ? C4869i40.d(context, (String) c6741p33.get(str), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) arrayList.size()))) - 1, 0))).longValue();
    }

    public final void b(Di3 di3, Vf3 vf3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d(vf3, jElapsedRealtime)) {
            this.i.put(vf3, Long.valueOf(jElapsedRealtime));
            X63.O.execute(new UC(this, di3.a(), vf3, c()));
        }
    }

    public final String c() {
        C8795wi3 c8795wi3 = this.e;
        return c8795wi3.i() ? (String) c8795wi3.g() : C6821pM0.c.a(this.g);
    }

    public final boolean d(Vf3 vf3, long j) {
        HashMap map = this.i;
        return map.get(vf3) == null || j - ((Long) map.get(vf3)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }
}
