package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public abstract class I63 {
    public static final Object a = new Object();

    public static final void a(long j, DV0 dv0, C7639sQ c7639sQ, int i) {
        int i2;
        C4643hD0 c4643hD0 = C4643hD0.t0;
        c7639sQ.d0(1255175522);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(dv0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c4643hD0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi c4506gi = C4506gi.a;
            F91 f91C = C4506gi.c();
            c4506gi.a();
            long j2 = C4506gi.c().m;
            c4506gi.a();
            Z93.a(c4643hD0, new WZ(3), ZF2.m(1515426553, c7639sQ, new T60(Qh3.l(f91C.t ? 0.22f : 0.16f, C4506gi.c().h, j2), j2, f91C, j, dv0)), c7639sQ, ((i2 >> 6) & 14) | 432, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new U60(i, 0, j, dv0);
        }
    }

    public static final void b(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
    }

    public static String c(String str) {
        return str != null ? "android-app://androidx.navigation/".concat(str) : "";
    }

    public static String d(Context context, int i) {
        if (i <= 16777215) {
            return String.valueOf(i);
        }
        try {
            return context.getResources().getResourceName(i);
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }
}
