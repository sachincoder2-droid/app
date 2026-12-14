package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: Qj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1704Qj2 implements InterfaceC2467Xs1 {
    public static final C2016Tj2 Q = new C2016Tj2(0, false, false, "", 0.0f);
    public long O;
    public final Object P;

    public /* synthetic */ C1704Qj2(YJ1 yj1, long j) {
        this.P = yj1;
        this.O = j;
    }

    public static Object b(C1704Qj2 c1704Qj2, String str) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c1704Qj2) {
            AbstractC8159uM.v(((LinkedHashMap) c1704Qj2.P).entrySet(), new C3252c20(jCurrentTimeMillis, c1704Qj2, 8), true);
            C1500Ok2 c1500Ok2 = (C1500Ok2) ((LinkedHashMap) c1704Qj2.P).get(d(str));
            obj = c1500Ok2 != null ? c1500Ok2.a : null;
        }
        return obj;
    }

    public static String d(String str) {
        return AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static void e(C1704Qj2 c1704Qj2, String str, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c1704Qj2) {
            AbstractC8159uM.v(((LinkedHashMap) c1704Qj2.P).entrySet(), new C3252c20(jCurrentTimeMillis, c1704Qj2, 8), true);
            String strD = d(str);
            ((LinkedHashMap) c1704Qj2.P).remove(strD);
            ((LinkedHashMap) c1704Qj2.P).put(strD, new C1500Ok2(jCurrentTimeMillis, obj));
            while (((LinkedHashMap) c1704Qj2.P).size() > 16) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1704Qj2.P;
                linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
            }
        }
    }

    public C1935Sp1 a(C9489zJ1 c9489zJ1, float f) {
        float fAbs;
        long jA;
        long jI = C1935Sp1.i(this.O, C1935Sp1.h(c9489zJ1.c, c9489zJ1.g));
        this.O = jI;
        EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
        EnumC1855Rv1 enumC1855Rv2 = (EnumC1855Rv1) this.P;
        if (enumC1855Rv2 == null) {
            fAbs = C1935Sp1.d(jI);
        } else {
            fAbs = Math.abs(enumC1855Rv2 == enumC1855Rv1 ? C1935Sp1.e(jI) : C1935Sp1.f(jI));
        }
        if (fAbs < f) {
            return null;
        }
        if (enumC1855Rv2 == null) {
            long j = this.O;
            jA = C1935Sp1.h(this.O, C1935Sp1.j(f, C1935Sp1.b(C1935Sp1.d(j), j)));
        } else {
            long j2 = this.O;
            float fE = enumC1855Rv2 == enumC1855Rv1 ? C1935Sp1.e(j2) : C1935Sp1.f(j2);
            long j3 = this.O;
            float fSignum = fE - (Math.signum(enumC1855Rv2 == enumC1855Rv1 ? C1935Sp1.e(j3) : C1935Sp1.f(j3)) * f);
            long j4 = this.O;
            float f2 = enumC1855Rv2 == enumC1855Rv1 ? C1935Sp1.f(j4) : C1935Sp1.e(j4);
            jA = enumC1855Rv2 == enumC1855Rv1 ? R73.a(fSignum, f2) : R73.a(f2, fSignum);
        }
        return new C1935Sp1(jA);
    }

    public int c() {
        if (!((C0302Cx) this.P).c()) {
            return 700;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.O == -1) {
            this.O = jUptimeMillis;
        }
        long j = jUptimeMillis - this.O;
        if (j <= 120000) {
            return 1000;
        }
        return j <= 300000 ? 2000 : 4000;
    }

    public C2558Yp0 f() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String strA0 = ((InterfaceC2469Xt) this.P).a0(this.O);
            this.O -= (long) strA0.length();
            if (strA0.length() == 0) {
                return new C2558Yp0((String[]) arrayList.toArray(new String[0]));
            }
            int iK = AbstractC5868ln2.K(strA0, ':', 1, false, 4);
            if (iK != -1) {
                String strSubstring = strA0.substring(0, iK);
                String strSubstring2 = strA0.substring(iK + 1);
                arrayList.add(strSubstring);
                arrayList.add(AbstractC5868ln2.s0(strSubstring2).toString());
            } else if (strA0.charAt(0) == ':') {
                String strSubstring3 = strA0.substring(1);
                arrayList.add("");
                arrayList.add(AbstractC5868ln2.s0(strSubstring3).toString());
            } else {
                arrayList.add("");
                arrayList.add(AbstractC5868ln2.s0(strA0).toString());
            }
        }
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
        ((AtomicLong) ((YJ1) this.P).Q).set(this.O);
    }

    public C1704Qj2(InterfaceC2469Xt interfaceC2469Xt) {
        this.P = interfaceC2469Xt;
        this.O = 262144L;
    }

    public C1704Qj2(int i) {
        switch (i) {
            case 3:
                this.O = 600000L;
                this.P = new LinkedHashMap();
                break;
            default:
                this.P = new ArrayList();
                this.O = 1L;
                break;
        }
    }

    public C1704Qj2(EnumC1855Rv1 enumC1855Rv1) {
        this.P = enumC1855Rv1;
        this.O = 0L;
    }

    public C1704Qj2(C0302Cx c0302Cx) {
        this.P = c0302Cx;
        this.O = -1L;
    }
}
