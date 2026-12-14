package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* JADX INFO: renamed from: tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8024tr {
    public static final C8024tr a = new C8024tr();
    public static final float b;

    static {
        float f = AbstractC5271ja2.a;
        float f2 = AbstractC5271ja2.c;
        b = 640;
    }

    public final void a(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, E92 e92, long j, C7639sQ c7639sQ, int i, int i2) {
        long j2;
        long jD;
        InterfaceC3170bi1 interfaceC3170bi2;
        float f3;
        float f4;
        E92 e93;
        int i3;
        InterfaceC3170bi1 interfaceC3170bi3;
        E92 e94;
        long j3;
        float f5;
        float f6;
        c7639sQ.d0(-1364277227);
        int i4 = i | 438;
        if ((i & 3072) == 0) {
            i4 = i | 1462;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                int i5 = c7639sQ.f(j2) ? 16384 : 8192;
                i4 |= i5;
            } else {
                j2 = j;
            }
            i4 |= i5;
        } else {
            j2 = j;
        }
        if ((i4 & 9363) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
            f5 = f;
            f6 = f2;
            e94 = e92;
            j3 = j2;
            interfaceC3170bi3 = interfaceC3170bi1;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f7 = AbstractC5271ja2.b;
                float f8 = AbstractC5271ja2.a;
                QW1 qw1 = ((H92) c7639sQ.l(I92.a)).e;
                int i6 = i4 & (-7169);
                if ((i2 & 16) != 0) {
                    jD = BM.d(19, c7639sQ);
                    interfaceC3170bi2 = c2527Yh1;
                    f3 = f7;
                    f4 = f8;
                    e93 = qw1;
                    i3 = i4 & (-64513);
                } else {
                    jD = j2;
                    interfaceC3170bi2 = c2527Yh1;
                    f3 = f7;
                    f4 = f8;
                    e93 = qw1;
                    i3 = i6;
                }
            } else {
                c7639sQ.V();
                i3 = i4 & (-7169);
                if ((i2 & 16) != 0) {
                    i3 = i4 & (-64513);
                }
                interfaceC3170bi2 = interfaceC3170bi1;
                f3 = f;
                f4 = f2;
                e93 = e92;
                jD = j2;
            }
            c7639sQ.s();
            String strE = AbstractC6756p63.e(R.string.m3c_bottom_sheet_drag_handle_description, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(interfaceC3170bi2, 0.0f, AbstractC6075ma2.a, 1);
            boolean zG = c7639sQ.g(strE);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new R8(strE, 1);
                c7639sQ.l0(objQ);
            }
            AbstractC0169Bp2.a(AbstractC5673l42.b(interfaceC3170bi1O, false, (InterfaceC0139Bi0) objQ), e93, jD, 0L, 0.0f, 0.0f, null, ZF2.m(-1039573072, c7639sQ, new C7488rr(f3, f4)), c7639sQ, 12582912 | ((i3 >> 6) & 896), 120);
            interfaceC3170bi3 = interfaceC3170bi2;
            e94 = e93;
            j3 = jD;
            f5 = f3;
            f6 = f4;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7756sr(this, interfaceC3170bi3, f5, f6, e94, j3, i, i2);
        }
    }
}
