package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Rh3 {
    public static CM a(CM cm) {
        C7926tU2 c7926tU2 = AbstractC4321g13.b;
        LW1 lw1 = LW1.S;
        if (!AbstractC9231yM.a(cm.b, AbstractC9231yM.a)) {
            return cm;
        }
        C4448gV1 c4448gV1 = (C4448gV1) cm;
        C7926tU2 c7926tU3 = c4448gV1.d;
        if (d(c7926tU3, c7926tU2)) {
            return cm;
        }
        float[] fArrA = c7926tU2.a();
        return new C4448gV1(c4448gV1.a, c4448gV1.h, c7926tU2, l(b((float[]) lw1.P, c7926tU3.a(), fArrA), c4448gV1.i), c4448gV1.k, c4448gV1.n, c4448gV1.e, c4448gV1.f, c4448gV1.g, -1);
    }

    public static final float[] b(float[] fArr, float[] fArr2, float[] fArr3) {
        n(fArr, fArr2);
        n(fArr, fArr3);
        return l(k(fArr), m(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b4, code lost:
    
        if (r6 >= 60000) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c5, code lost:
    
        if (r6 >= 60000) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:?, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.EnumC3887eP0 c(int r5, long r6, java.lang.String r8, boolean r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Rh3.c(int, long, java.lang.String, boolean, boolean, boolean):eP0");
    }

    public static final boolean d(C7926tU2 c7926tU2, C7926tU2 c7926tU3) {
        if (c7926tU2 == c7926tU3) {
            return true;
        }
        return Math.abs(c7926tU2.a - c7926tU3.a) < 0.001f && Math.abs(c7926tU2.b - c7926tU3.b) < 0.001f;
    }

    public static final C3627dR e(CM cm, CM cm2, int i) {
        if (cm == cm2) {
            return new C3092bR(cm, cm, 1);
        }
        long j = AbstractC9231yM.a;
        return (AbstractC9231yM.a(cm.b, j) && AbstractC9231yM.a(cm2.b, j)) ? new C3359cR((C4448gV1) cm, (C4448gV1) cm2, i) : new C3627dR(cm, cm2, i);
    }

    public static final void f(String str, String str2, ArrayList arrayList) {
        arrayList.add(new C0119Bd0(str, 3, str2));
    }

    public static final void g(String str, String str2, ArrayList arrayList) {
        arrayList.add(new C0119Bd0(str, 1, str2));
    }

    public static final void h(String str, String str2, ArrayList arrayList) {
        arrayList.add(new C0119Bd0(str, 2, str2));
    }

    public static int i(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (AbstractC5868ln2.x(lowerCase, "location is not supported", false)) {
            return 5;
        }
        if (AbstractC5868ln2.x(lowerCase, "api key not valid", false) || AbstractC5868ln2.x(lowerCase, "api key expired", false) || AbstractC5868ln2.x(lowerCase, "invalid api key", false)) {
            return 1;
        }
        if (AbstractC5868ln2.x(lowerCase, "denied access", false) || AbstractC5868ln2.x(lowerCase, "permission_denied", false) || (AbstractC5868ln2.x(lowerCase, "consumer", false) && (AbstractC5868ln2.x(lowerCase, "disabled", false) || AbstractC5868ln2.x(lowerCase, "suspended", false)))) {
            return 3;
        }
        return (AbstractC5868ln2.x(lowerCase, "authentication credentials", false) || AbstractC5868ln2.x(lowerCase, "unregistered callers", false) || AbstractC5868ln2.x(lowerCase, "unauthenticated", false)) ? 2 : 4;
    }

    public static String j(String str) {
        Object nu1;
        try {
            nu1 = new URI(str).getHost();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        String lowerCase = str2 != null ? AbstractC5868ln2.X("www.", str2).toLowerCase(Locale.ROOT) : null;
        return lowerCase == null ? "" : lowerCase;
    }

    public static final float[] k(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static final float[] l(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        float f7 = (f5 * f6) + (f3 * f4) + (f * f2);
        float f8 = fArr[1];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = (f10 * f6) + (f9 * f4) + (f8 * f2);
        float f12 = fArr[2];
        float f13 = fArr[5];
        float f14 = fArr[8];
        float f15 = (f6 * f14) + (f4 * f13) + (f2 * f12);
        float f16 = fArr2[3];
        float f17 = fArr2[4];
        float f18 = fArr2[5];
        float f19 = (f5 * f18) + (f3 * f17) + (f * f16);
        float f20 = (f10 * f18) + (f9 * f17) + (f8 * f16);
        float f21 = (f18 * f14) + (f17 * f13) + (f16 * f12);
        float f22 = fArr2[6];
        float f23 = fArr2[7];
        float f24 = (f3 * f23) + (f * f22);
        float f25 = fArr2[8];
        return new float[]{f7, f11, f15, f19, f20, f21, (f5 * f25) + f24, (f10 * f25) + (f9 * f23) + (f8 * f22), (f14 * f25) + (f13 * f23) + (f12 * f22)};
    }

    public static final float[] m(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0] * f;
        float f3 = fArr[1];
        float f4 = fArr2[1] * f3;
        float f5 = fArr[2];
        return new float[]{f2, f4, fArr2[2] * f5, fArr2[3] * f, fArr2[4] * f3, fArr2[5] * f5, f * fArr2[6], f3 * fArr2[7], f5 * fArr2[8]};
    }

    public static final void n(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
    }

    public static long o(int i, EnumC3887eP0 enumC3887eP0, boolean z) {
        PN1.O.getClass();
        long j = PN1.P.j(0L, 1001L);
        if (enumC3887eP0 == EnumC3887eP0.P || enumC3887eP0 == EnumC3887eP0.U || enumC3887eP0 == EnumC3887eP0.V || enumC3887eP0 == EnumC3887eP0.W) {
            return 0L;
        }
        long j2 = enumC3887eP0 == EnumC3887eP0.R ? 5000L : 1000L;
        if (i < 1) {
            i = 1;
        }
        int i2 = i - 1;
        if (i2 > 20) {
            i2 = 20;
        }
        long j3 = j2 << i2;
        long j4 = z ? 15000L : 60000L;
        if (j3 > j4 || j3 < 0) {
            j3 = j4;
        }
        return j3 + AbstractC9316yf3.j(j, 0L, 1000L);
    }
}
