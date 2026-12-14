package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class I80 {
    public final /* synthetic */ C0335Df0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ InterfaceC0141Bi2 f;
    public final /* synthetic */ InterfaceC6123mk1 g;
    public final /* synthetic */ InterfaceC0139Bi0 h;
    public final /* synthetic */ C8322uy1 i;
    public final /* synthetic */ C8322uy1 j;

    public I80(C0335Df0 c0335Df0, boolean z, String str, String str2, String str3, InterfaceC0141Bi2 interfaceC0141Bi2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC0139Bi0 interfaceC0139Bi0, C8322uy1 c8322uy1, C8322uy1 c8322uy2) {
        this.a = c0335Df0;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = interfaceC0141Bi2;
        this.g = interfaceC6123mk1;
        this.h = interfaceC0139Bi0;
        this.i = c8322uy1;
        this.j = c8322uy2;
    }

    public final void a(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, X02 x02, boolean z2, E92 e92, long j, float f, float f2, C6685or c6685or, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        boolean z3;
        int i5;
        float f3;
        E92 e93;
        long j2;
        float f4;
        C6685or c6685or2;
        InterfaceC3170bi1 interfaceC3170bi2;
        X02 x03;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        X02 x04;
        boolean z4;
        E92 e94;
        long j3;
        float f5;
        float f6;
        C6685or c6685or3;
        c7639sQ.d0(720925481);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i7 = i3 | 384;
        if ((i & 3072) == 0) {
            i7 = i3 | 1408;
        }
        int i8 = i7 | 24576;
        if ((196608 & i) == 0) {
            i8 = 90112 | i7;
        }
        if ((1572864 & i) == 0) {
            i8 |= 524288;
        }
        int i9 = i8 | 918552576;
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.i(jn) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.g(this) ? 32 : 16;
        }
        if ((306783379 & i9) == 306783378 && (i4 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            x04 = x02;
            z4 = z2;
            e94 = e92;
            j3 = j;
            f5 = f;
            f6 = f2;
            c6685or3 = c6685or;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                X02 x02C = AbstractC9058xh3.c(0, c7639sQ, 0, 1);
                float f7 = AbstractC4225ff1.a;
                E92 e92A = I92.a(AbstractC0024Af1.b, c7639sQ);
                long jD = BM.d(37, c7639sQ);
                z3 = true;
                i5 = i9 & (-4135937);
                f3 = AbstractC4225ff1.a;
                e93 = e92A;
                j2 = jD;
                f4 = AbstractC4225ff1.b;
                c6685or2 = null;
                interfaceC3170bi2 = c2527Yh1;
                x03 = x02C;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                x03 = x02;
                z3 = z2;
                e93 = e92;
                j2 = j;
                f3 = f;
                f4 = f2;
                c6685or2 = c6685or;
                i5 = i9 & (-4135937);
            }
            c7639sQ.s();
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(UG2.a, C8770wd3.X);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            View view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            GY gy = (GY) c7639sQ.l(CQ.f);
            WeakHashMap weakHashMap = C7930tV2.v;
            int i10 = UF0.o(c7639sQ).f.e().b;
            c7639sQ.b0(321499814);
            if (z) {
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = new C7879tJ(interfaceC6123mk1, 12);
                    c7639sQ.l0(objQ2);
                }
                N80.b(view, gy, (InterfaceC0035Ai0) objQ2, c7639sQ, 384);
            }
            c7639sQ.r(false);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                objQ3 = new C7195qk1(Boolean.FALSE);
                c7639sQ.l0(objQ3);
            }
            C7195qk1 c7195qk1 = (C7195qk1) objQ3;
            c7195qk1.c.setValue(Boolean.valueOf(z));
            if (((Boolean) c7195qk1.b.getValue()).booleanValue() || ((Boolean) c7195qk1.c.getValue()).booleanValue()) {
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == obj) {
                    objQ4 = T03.h(new BE2(BE2.b), H53.Y);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ4;
                boolean zG = c7639sQ.g(gy) | c7639sQ.e(i10);
                Object objQ5 = c7639sQ.Q();
                if (zG || objQ5 == obj) {
                    objQ5 = new F80(gy, i10, interfaceC6123mk1, new C7808t3(interfaceC6123mk2, 13));
                    c7639sQ.l0(objQ5);
                }
                F80 f80 = (F80) objQ5;
                E80 e80 = E80.a;
                String str = ((C3155bf1) this.g.getValue()).a;
                Object obj2 = (AccessibilityManager) ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getSystemService("accessibility");
                boolean zH = c7639sQ.h(true) | c7639sQ.h(true);
                Object objQ6 = c7639sQ.Q();
                if (zH || objQ6 == obj) {
                    objQ6 = new AO0(true, true);
                    c7639sQ.l0(objQ6);
                }
                AO0 ao0 = (AO0) objQ6;
                InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
                boolean zG2 = c7639sQ.g(ao0) | c7639sQ.i(obj2);
                Object objQ7 = c7639sQ.Q();
                if (zG2 || objQ7 == obj) {
                    objQ7 = new C1(0, ao0, obj2);
                    c7639sQ.l0(objQ7);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ7;
                boolean zG3 = c7639sQ.g(ao0) | c7639sQ.i(obj2);
                Object objQ8 = c7639sQ.Q();
                if (zG3 || objQ8 == obj) {
                    i6 = 0;
                    objQ8 = new D1(0, ao0, obj2);
                    c7639sQ.l0(objQ8);
                } else {
                    i6 = 0;
                }
                AbstractC4624h83.e(interfaceC6289nN0, interfaceC0139Bi0, (InterfaceC0035Ai0) objQ8, c7639sQ, i6);
                int i11 = !((Boolean) ao0.getValue()).booleanValue() ? 393248 : 393216;
                if (AbstractC2894ag3.b(str, "PrimaryEditable") || (AbstractC2894ag3.b(str, "SecondaryEditable") && !((Boolean) ao0.getValue()).booleanValue())) {
                    i11 |= 8;
                }
                AbstractC4208fc.a(f80, interfaceC0035Ai0, new KJ1(i11, true, true, true, true, false), ZF2.m(-1082380263, c7639sQ, new C80(this, interfaceC3170bi2, z3, c7195qk1, interfaceC6123mk2, x03, e93, j2, f3, f4, c6685or2, jn)), c7639sQ, (i5 & 112) | 3072, 0);
            }
            interfaceC3170bi3 = interfaceC3170bi2;
            x04 = x03;
            z4 = z3;
            e94 = e93;
            j3 = j2;
            f5 = f3;
            f6 = f4;
            c6685or3 = c6685or2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new D80(this, z, interfaceC0035Ai0, interfaceC3170bi3, x04, z4, e94, j3, f5, f6, c6685or3, jn, i, i2);
        }
    }

    public final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1) {
        InterfaceC3170bi1 interfaceC3170bi1A = a.a(interfaceC3170bi1, this.a);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC6123mk1 interfaceC6123mk1 = this.g;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.h;
        boolean z = this.b;
        EU eu = new EU(interfaceC6123mk1, interfaceC0139Bi0, z, 2);
        return interfaceC3170bi1A.k(AbstractC5673l42.b(AbstractC2456Xp2.a(c2527Yh1, eu, new L80(eu, null)), false, new M80(z, this.c, this.d, this.e, eu, this.f)));
    }
}
