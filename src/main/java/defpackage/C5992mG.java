package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Map;

/* JADX INFO: renamed from: mG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5992mG extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ BI Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5992mG(boolean z, BI bi, int i, int i2) {
        super(3);
        this.P = z;
        this.Q = bi;
        this.R = i;
        this.S = i2;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:69:0x012c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(interfaceC3385cX1) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(AbstractC7183qh3.a(d.l(c2527Yh1, AbstractC0039Aj0.B1), RW1.b(AbstractC0039Aj0.E)), C0247Cj0.a, AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            Map map = AbstractC5481kM0.a;
            BI bi = this.Q;
            switch (bi.a) {
                case "special":
                    i = 6;
                    break;
                case "tactics":
                    i = 2;
                    break;
                case "bishop":
                    i = 3;
                    break;
                case "opening":
                    i = 9;
                    break;
                case "knight":
                    i = 2;
                    break;
                case "values":
                    i = 5;
                    break;
                case "king":
                    i = 6;
                    break;
                case "pawn":
                    i = 1;
                    break;
                case "rook":
                    i = 4;
                    break;
                case "check":
                case "mates":
                    i = 6;
                    break;
                case "queen":
                    i = 5;
                    break;
                case "capture":
                    i = 9;
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                c7639sQ.b0(-1763816572);
                InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 34);
                c7639sQ.b0(-1763815673);
                boolean zE = c7639sQ.e(i);
                Object objQ = c7639sQ.Q();
                if (zE || objQ == C6300nQ.a) {
                    objQ = new C5268ja(i, 1);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC6106mg3.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
                c7639sQ.r(false);
                z = true;
                i2 = 0;
            } else {
                c7639sQ.b0(1156367386);
                i2 = 0;
                DA2.b(String.valueOf(this.R + 1), null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.Z, c7639sQ, 0, 1572864, 65530);
                c7639sQ = c7639sQ;
                c7639sQ.r(false);
                z = true;
            }
            c7639sQ.r(z);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 12));
            InterfaceC3170bi1 interfaceC3170bi1A = interfaceC3385cX1.a(z);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, i2);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C7639sQ c7639sQ2 = c7639sQ;
            DA2.b(AbstractC5952m63.i(AbstractC5481kM0.a(bi.a), c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (ZA2) c7639sQ.l(DA2.a), c7639sQ2, 0, 0, 65530);
            DA2.b(AbstractC5952m63.j(R.string.toolsui_chess_learn_progress, new Object[]{String.valueOf(this.S), String.valueOf(bi.c.size())}, c7639sQ2), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ2, 0, 1572864, 65530);
            c7639sQ2.r(true);
            if (this.P) {
                AbstractC3760dw0.a(AbstractC6726p03.n(), null, null, C0247Cj0.A, c7639sQ2, 48, 4);
            }
        }
        return UG2.a;
    }
}
