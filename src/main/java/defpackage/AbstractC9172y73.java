package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.File;

/* JADX INFO: renamed from: y73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9172y73 {
    public static final C7958tc0 a;
    public static final C7958tc0[] b;

    static {
        C7958tc0 c7958tc0 = new C7958tc0(1L, "CLIENT_TELEMETRY");
        a = c7958tc0;
        b = new C7958tc0[]{c7958tc0};
    }

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(1659978925);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1443376756);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = C9354yo1.k.i(context);
                c7639sQ.l0(objQ);
            }
            C9354yo1 c9354yo1 = (C9354yo1) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c9354yo1.f, c7639sQ);
            A03.e(c7639sQ, new C0060Ao1(c9354yo1, null), UG2.a);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1174214493, c7639sQ, new C0858Ig(interfaceC6123mk1F, c9354yo1, context, 16)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008a  */
    public static final void b(C8282uo1 c8282uo1, C5806la1 c5806la1, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        c7639sQ.d0(625637716);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c8282uo1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c5806la1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String str = c8282uo1.e;
            int iHashCode = str.hashCode();
            if (iHashCode != -1867169789) {
                if (iHashCode != 105650780) {
                    if (iHashCode == 1124446108 && str.equals("warning")) {
                        C4506gi.a.a();
                        j = C4506gi.c().m;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().q;
                    }
                } else if (str.equals("offer")) {
                    C4506gi.a.a();
                    j = C4506gi.c().k;
                } else {
                    C4506gi.a.a();
                    j = C4506gi.c().q;
                }
            } else if (str.equals("success")) {
                C4506gi.a.a();
                j = C4506gi.c().n;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().q;
            }
            AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(1472722180, c7639sQ, new C9228yL0(c8282uo1, j, c5806la1, 1)), c7639sQ, 12582918, 126);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(c8282uo1, c5806la1, i, 1);
        }
    }

    public static U90 c(N90 n90) {
        float[] fArr = n90.f;
        float f = (fArr[0] + fArr[2]) / 2.0f;
        float f2 = (fArr[1] + fArr[3]) / 2.0f;
        float f3 = ((fArr[7] + fArr[9]) / 2.0f) - f2;
        return new U90((fArr[4] - f) / AbstractC9316yf3.b(n90.a(), 1.0f), (fArr[5] - f2) / (Math.abs(f3) >= 1.0f ? f3 : 1.0f));
    }

    public static final void d(String str) {
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TAPSEND ".concat(str));
    }
}
