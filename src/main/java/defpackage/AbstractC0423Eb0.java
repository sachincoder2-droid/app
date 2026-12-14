package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Eb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0423Eb0 {
    public static volatile int c;
    public static volatile C0319Db0 d;
    public static volatile long e;
    public static final C2305We a = new C2305We(4, 2, 2);
    public static volatile String b = "";
    public static volatile String f = "";

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:97:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static C0319Db0 a(Context context, Bitmap bitmap, String str) {
        Q90 q90B;
        Object nu1;
        C2305We c2305We;
        C9561zb0 c9561zb0 = C9561zb0.a;
        C9561zb0.e(context);
        Float fValueOf = null;
        if (C9561zb0.f() || (q90B = Q90.m.b(context)) == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            nu1 = Q90.b(q90B, bitmap, C9561zb0.c());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            String simpleName = thA.getClass().getSimpleName();
            String message = thA.getMessage();
            AbstractC7896tN0.l("FACE analyse failed ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(120, message) : null);
            return null;
        }
        List list = (List) nu1;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (str.equals(b)) {
            C0319Db0 c0319Db0 = d;
            if (jElapsedRealtime2 - (c0319Db0 != null ? c0319Db0.a : 0L) > 4000) {
                c2305We = a;
                synchronized (c2305We) {
                    ((C8791wi) c2305We.Q).clear();
                }
            }
        } else {
            c2305We = a;
            synchronized (c2305We) {
                ((C8791wi) c2305We.Q).clear();
            }
        }
        b = str;
        c = list.isEmpty() ? c + 1 : 0;
        if (c >= 2) {
            C2305We c2305We2 = a;
            synchronized (c2305We2) {
                ((C8791wi) c2305We2.Q).clear();
            }
        }
        C2305We c2305We3 = a;
        c2305We3.e(list);
        boolean z = c2305We3.g() >= c2305We3.P || c >= 2;
        C0319Db0 c0319Db1 = new C0319Db0(jElapsedRealtime2, str, list, z ? c2305We3.h() : Q50.O, z);
        d = c0319Db1;
        long j = jElapsedRealtime2 - jElapsedRealtime;
        String strF = K73.f(list);
        if (!strF.equals(f) || jElapsedRealtime2 - e >= 10000) {
            f = strF;
            e = jElapsedRealtime2;
            Map mapO = AbstractC3137bb3.o(new C4854i10(1, list));
            Iterator it = list.iterator();
            if (it.hasNext()) {
                float fMax = ((P90) it.next()).b.c;
                while (it.hasNext()) {
                    fMax = Math.max(fMax, ((P90) it.next()).b.c);
                }
                fValueOf = Float.valueOf(fMax);
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
            File file2 = AbstractC3806e6.a;
            String str2 = c0319Db1.b;
            int size = c0319Db1.c.size();
            Integer num = (Integer) mapO.get(EnumC2866ab0.O);
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) mapO.get(EnumC2866ab0.P);
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            Integer num3 = (Integer) mapO.get(EnumC2866ab0.Q);
            int iIntValue3 = num3 != null ? num3.intValue() : 0;
            Integer num4 = (Integer) mapO.get(EnumC2866ab0.R);
            int iIntValue4 = num4 != null ? num4.intValue() : 0;
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
            StringBuilder sbL = AbstractC1329Mu.l("FACE scan lens=", size, str2, " n=", " id=");
            AbstractC0094Ax.x(sbL, iIntValue, " unsure=", iIntValue2, " unk=");
            AbstractC0094Ax.x(sbL, iIntValue3, " small=", iIntValue4, " best=");
            sbL.append(str3);
            sbL.append(" ms=");
            sbL.append(j);
            AbstractC3806e6.c(sbL.toString());
        }
        return c0319Db1;
    }
}
