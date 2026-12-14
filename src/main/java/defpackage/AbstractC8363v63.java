package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: v63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8363v63 {
    public static final C6298nP1 a = new C6298nP1(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final boolean a(C6298nP1 c6298nP1, long j) {
        float fE = C1935Sp1.e(j);
        if (c6298nP1.a <= fE && fE <= c6298nP1.c) {
            float f = C1935Sp1.f(j);
            if (c6298nP1.b <= f && f <= c6298nP1.d) {
                return true;
            }
        }
        return false;
    }

    public static Set b() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0112  */
    public static final long c(C7811t32 c7811t32, long j, Q22 q22) {
        InterfaceC7876tI0 interfaceC7876tI0;
        InterfaceC7876tI0 interfaceC7876tI0C;
        int iB;
        long jB;
        int iF;
        int iF2;
        float fH;
        float fB;
        int iF3;
        C9066xj1 c9066xj1 = (C9066xj1) c7811t32.a.c.e(q22.c);
        if (c9066xj1 == null || (interfaceC7876tI0 = c7811t32.k) == null || (interfaceC7876tI0C = c9066xj1.c()) == null) {
            return 9205357640488583168L;
        }
        InterfaceC0035Ai0 interfaceC0035Ai0 = c9066xj1.c;
        GA2 ga2 = (GA2) interfaceC0035Ai0.a();
        int iB2 = ga2 == null ? 0 : c9066xj1.b(ga2);
        int i = q22.b;
        if (i > iB2) {
            return 9205357640488583168L;
        }
        float fE = C1935Sp1.e(interfaceC7876tI0C.t(interfaceC7876tI0, ((C1935Sp1) c7811t32.q.getValue()).a));
        GA2 ga3 = (GA2) interfaceC0035Ai0.a();
        if (ga3 != null && (iB = c9066xj1.b(ga3)) >= 1) {
            int iF4 = ga3.f(AbstractC9316yf3.i(i, 0, iB - 1));
            jB = Pa3.b(ga3.i(iF4), ga3.e(iF4, true));
        } else {
            jB = SA2.b;
        }
        if (SA2.b(jB)) {
            GA2 ga4 = (GA2) interfaceC0035Ai0.a();
            fH = (ga4 != null && (iF3 = ga4.f(i)) < ga4.b.f) ? ga4.g(iF3) : -1.0f;
        } else {
            int i2 = (int) (jB >> 32);
            GA2 ga5 = (GA2) interfaceC0035Ai0.a();
            float fG = (ga5 != null && (iF = ga5.f(i2)) < ga5.b.f) ? ga5.g(iF) : -1.0f;
            int i3 = ((int) (4294967295L & jB)) - 1;
            GA2 ga6 = (GA2) interfaceC0035Ai0.a();
            float fH2 = (ga6 != null && (iF2 = ga6.f(i3)) < ga6.b.f) ? ga6.h(iF2) : -1.0f;
            fH = AbstractC9316yf3.h(fE, Math.min(fG, fH2), Math.max(fG, fH2));
        }
        if (fH == -1.0f) {
            return 9205357640488583168L;
        }
        if (!C3568dC0.a(j, 0L) && Math.abs(fE - fH) > ((int) (j >> 32)) / 2) {
            return 9205357640488583168L;
        }
        GA2 ga7 = (GA2) interfaceC0035Ai0.a();
        if (ga7 == null) {
            fB = -1.0f;
        } else {
            int iF5 = ga7.f(i);
            C7994tj1 c7994tj1 = ga7.b;
            if (iF5 >= c7994tj1.f) {
                fB = -1.0f;
            } else {
                float fD = c7994tj1.d(iF5);
                fB = ((c7994tj1.b(iF5) - fD) / 2) + fD;
            }
        }
        if (fB == -1.0f) {
            return 9205357640488583168L;
        }
        return interfaceC7876tI0.t(interfaceC7876tI0C, R73.a(fH, fB));
    }

    public static final C6298nP1 e(InterfaceC7876tI0 interfaceC7876tI0) {
        C6298nP1 c6298nP1E = Sg3.e(interfaceC7876tI0);
        long jF = interfaceC7876tI0.f(c6298nP1E.f());
        long jF2 = interfaceC7876tI0.f(R73.a(c6298nP1E.c, c6298nP1E.d));
        return new C6298nP1(C1935Sp1.e(jF), C1935Sp1.f(jF), C1935Sp1.e(jF2), C1935Sp1.f(jF2));
    }
}
