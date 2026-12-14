package defpackage;

import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import java.util.Set;

/* JADX INFO: renamed from: l13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5659l13 {
    public static final C2659Zo1 a;
    public static final C2659Zo1 b;
    public static final C2659Zo1 c;
    public static final C2659Zo1 d;
    public static final C2659Zo1 e;
    public static final L50 f = new L50(false);
    public static final L50 g = new L50(true);

    static {
        int i = 7;
        a = new C2659Zo1("COMPLETING_ALREADY", i);
        b = new C2659Zo1("COMPLETING_WAITING_CHILDREN", i);
        c = new C2659Zo1("COMPLETING_RETRY", i);
        d = new C2659Zo1("TOO_LATE_TO_CANCEL", i);
        e = new C2659Zo1("SEALED", i);
    }

    public static final int a(long j, long j2) {
        boolean z = ((int) (j & 4294967295L)) != 0;
        if (z != (((int) (4294967295L & j2)) != 0)) {
            return z ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
    }

    public static final float b(long j, float f2, GY gy) {
        float fC;
        long jB = C3298cB2.b(j);
        if (C3566dB2.a(jB, 4294967296L)) {
            if (gy.p() <= 1.05d) {
                return gy.l0(j);
            }
            fC = C3298cB2.c(j) / C3298cB2.c(gy.r0(f2));
        } else {
            if (!C3566dB2.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = C3298cB2.c(j);
        }
        return fC * f2;
    }

    public static Object c(C1750Qv0 c1750Qv0, String str, int i, Set set, Long l, AbstractC4710hU abstractC4710hU) {
        c1750Qv0.getClass();
        return AbstractC5030if3.h(c1750Qv0.f, new C1230Lv0(c1750Qv0, str, true, l, set, i, null), abstractC4710hU);
    }

    public static final void d(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(Qh3.n(j)), i, i2, 33);
        }
    }

    public static final void e(Spannable spannable, long j, GY gy, int i, int i2) {
        long jB = C3298cB2.b(j);
        if (C3566dB2.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(AbstractC7404rY0.l(gy.l0(j)), false), i, i2, 33);
        } else if (C3566dB2.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(C3298cB2.c(j)), i, i2, 33);
        }
    }

    public static final Object f(Object obj) {
        InterfaceC1766Qz0 interfaceC1766Qz0;
        C1870Rz0 c1870Rz0 = obj instanceof C1870Rz0 ? (C1870Rz0) obj : null;
        return (c1870Rz0 == null || (interfaceC1766Qz0 = c1870Rz0.a) == null) ? obj : interfaceC1766Qz0;
    }
}
