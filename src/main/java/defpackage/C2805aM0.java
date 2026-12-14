package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: renamed from: aM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2805aM0 {
    public final InterfaceC0139Bi0 a;
    public final RA0 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C6775pA2 j;
    public GA2 k;
    public InterfaceC2247Vp1 l;
    public C6298nP1 m;
    public C6298nP1 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = C7672sY0.a();
    public final Matrix q = new Matrix();

    public C2805aM0(C9024xb c9024xb, RA0 ra0) {
        this.a = c9024xb;
        this.b = ra0;
    }

    public final void a() {
        EnumC6050mU1 enumC6050mU1;
        RA0 ra0 = this.b;
        if (ra0.n().isActive((View) ra0.P)) {
            float[] fArr = this.p;
            C7672sY0.d(fArr);
            this.a.k(new C7672sY0(fArr));
            C6298nP1 c6298nP1 = this.n;
            C7672sY0.h(-c6298nP1.a, -c6298nP1.b, 0.0f, fArr);
            Matrix matrix = this.q;
            AbstractC4738ha3.f(matrix, fArr);
            C6775pA2 c6775pA2 = this.j;
            InterfaceC2247Vp1 interfaceC2247Vp1 = this.l;
            GA2 ga2 = this.k;
            C6298nP1 c6298nP2 = this.m;
            C6298nP1 c6298nP3 = this.n;
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.o;
            builder.reset();
            builder.setMatrix(matrix);
            long j = c6775pA2.b;
            int iE = SA2.e(j);
            builder.setSelectionRange(iE, SA2.d(j));
            EnumC6050mU1 enumC6050mU2 = EnumC6050mU1.P;
            if (!z || iE < 0) {
                enumC6050mU1 = enumC6050mU2;
            } else {
                int iD = interfaceC2247Vp1.d(iE);
                C6298nP1 c6298nP1C = ga2.c(iD);
                float fH = AbstractC9316yf3.h(c6298nP1C.a, 0.0f, (int) (ga2.c >> 32));
                boolean zC = AbstractC7183qh3.c(c6298nP2, fH, c6298nP1C.b);
                boolean zC2 = AbstractC7183qh3.c(c6298nP2, fH, c6298nP1C.d);
                boolean z5 = ga2.a(iD) == enumC6050mU2;
                int i = (zC || zC2) ? 1 : 0;
                if (!zC || !zC2) {
                    i |= 2;
                }
                int i2 = z5 ? i | 4 : i;
                float f = c6298nP1C.b;
                float f2 = c6298nP1C.d;
                enumC6050mU1 = enumC6050mU2;
                builder.setInsertionMarkerLocation(fH, f, f2, f2, i2);
            }
            if (z2) {
                SA2 sa2 = c6775pA2.c;
                int iE2 = sa2 != null ? SA2.e(sa2.a) : -1;
                int iD2 = sa2 != null ? SA2.d(sa2.a) : -1;
                if (iE2 >= 0 && iE2 < iD2) {
                    builder.setComposingText(iE2, c6775pA2.a.O.subSequence(iE2, iD2));
                    int iD3 = interfaceC2247Vp1.d(iE2);
                    int iD4 = interfaceC2247Vp1.d(iD2);
                    float[] fArr2 = new float[(iD4 - iD3) * 4];
                    ga2.b.a(Pa3.b(iD3, iD4), fArr2);
                    while (iE2 < iD2) {
                        int iD5 = interfaceC2247Vp1.d(iE2);
                        int i3 = (iD5 - iD3) * 4;
                        float f3 = fArr2[i3];
                        float f4 = fArr2[i3 + 1];
                        int i4 = iD3;
                        float f5 = fArr2[i3 + 2];
                        float f6 = fArr2[i3 + 3];
                        int i5 = iD2;
                        int i6 = (c6298nP2.c <= f3 || f5 <= c6298nP2.a || c6298nP2.d <= f4 || f6 <= c6298nP2.b) ? 0 : 1;
                        if (!AbstractC7183qh3.c(c6298nP2, f3, f4) || !AbstractC7183qh3.c(c6298nP2, f5, f6)) {
                            i6 |= 2;
                        }
                        if (ga2.a(iD5) == enumC6050mU1) {
                            i6 |= 4;
                        }
                        builder.addCharacterBounds(iE2, f3, f4, f5, f6, i6);
                        iE2++;
                        iD3 = i4;
                        iD2 = i5;
                    }
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && z3) {
                OV.a(builder, c6298nP3);
            }
            if (i7 >= 34 && z4) {
                QV.a(builder, ga2, c6298nP2);
            }
            ra0.n().updateCursorAnchorInfo((View) ra0.P, builder.build());
            this.e = false;
        }
    }
}
