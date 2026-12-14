package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public final class RV {
    public final PJ1 a;
    public final C7398rW2 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C6775pA2 j;
    public GA2 k;
    public InterfaceC2247Vp1 l;
    public C6298nP1 n;
    public C6298nP1 o;
    public final Object c = new Object();
    public InterfaceC0139Bi0 m = WR.d0;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = C7672sY0.a();
    public final Matrix r = new Matrix();

    public RV(PJ1 pj1, C7398rW2 c7398rW2) {
        this.a = pj1;
        this.b = c7398rW2;
    }

    public final void a() {
        EnumC6050mU1 enumC6050mU1;
        C7398rW2 c7398rW2 = this.b;
        if (((InputMethodManager) ((InterfaceC2793aJ0) c7398rW2.Q).getValue()).isActive((View) c7398rW2.P)) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.m;
            float[] fArr = this.q;
            interfaceC0139Bi0.k(new C7672sY0(fArr));
            C6608oa c6608oa = (C6608oa) this.a;
            c6608oa.z();
            C7672sY0.g(fArr, c6608oa.D0);
            float fE = C1935Sp1.e(c6608oa.H0);
            float f = C1935Sp1.f(c6608oa.H0);
            float[] fArr2 = c6608oa.C0;
            C7672sY0.d(fArr2);
            C7672sY0.h(fE, f, 0.0f, fArr2);
            AbstractC0834Ia.e(fArr, fArr2);
            Matrix matrix = this.r;
            AbstractC4738ha3.f(matrix, fArr);
            C6775pA2 c6775pA2 = this.j;
            InterfaceC2247Vp1 interfaceC2247Vp1 = this.l;
            GA2 ga2 = this.k;
            C6298nP1 c6298nP1 = this.n;
            C6298nP1 c6298nP2 = this.o;
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.p;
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
                boolean zC = AbstractC8333v03.c(c6298nP1, fH, c6298nP1C.b);
                boolean zC2 = AbstractC8333v03.c(c6298nP1, fH, c6298nP1C.d);
                boolean z5 = ga2.a(iD) == enumC6050mU2;
                int i = (zC || zC2) ? 1 : 0;
                if (!zC || !zC2) {
                    i |= 2;
                }
                int i2 = z5 ? i | 4 : i;
                float f2 = c6298nP1C.b;
                float f3 = c6298nP1C.d;
                enumC6050mU1 = enumC6050mU2;
                builder.setInsertionMarkerLocation(fH, f2, f3, f3, i2);
            }
            if (z2) {
                SA2 sa2 = c6775pA2.c;
                int iE2 = sa2 != null ? SA2.e(sa2.a) : -1;
                int iD2 = sa2 != null ? SA2.d(sa2.a) : -1;
                if (iE2 >= 0 && iE2 < iD2) {
                    builder.setComposingText(iE2, c6775pA2.a.O.subSequence(iE2, iD2));
                    int iD3 = interfaceC2247Vp1.d(iE2);
                    int iD4 = interfaceC2247Vp1.d(iD2);
                    float[] fArr3 = new float[(iD4 - iD3) * 4];
                    ga2.b.a(Pa3.b(iD3, iD4), fArr3);
                    while (iE2 < iD2) {
                        int iD5 = interfaceC2247Vp1.d(iE2);
                        int i3 = (iD5 - iD3) * 4;
                        float f4 = fArr3[i3];
                        float f5 = fArr3[i3 + 1];
                        int i4 = iD2;
                        float f6 = fArr3[i3 + 2];
                        float f7 = fArr3[i3 + 3];
                        int i5 = iD3;
                        int i6 = (c6298nP1.c <= f4 || f6 <= c6298nP1.a || c6298nP1.d <= f5 || f7 <= c6298nP1.b) ? 0 : 1;
                        if (!AbstractC8333v03.c(c6298nP1, f4, f5) || !AbstractC8333v03.c(c6298nP1, f6, f7)) {
                            i6 |= 2;
                        }
                        if (ga2.a(iD5) == enumC6050mU1) {
                            i6 |= 4;
                        }
                        builder.addCharacterBounds(iE2, f4, f5, f6, f7, i6);
                        iE2++;
                        iD2 = i4;
                        iD3 = i5;
                        fArr3 = fArr3;
                    }
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && z3) {
                NV.a(builder, c6298nP2);
            }
            if (i7 >= 34 && z4) {
                PV.a(builder, ga2, c6298nP1);
            }
            ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW2.Q).getValue()).updateCursorAnchorInfo((View) c7398rW2.P, builder.build());
            this.e = false;
        }
    }
}
