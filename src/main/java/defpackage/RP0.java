package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RP0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RP0(FW1 fw1, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.T = fw1;
        this.U = interfaceC0035Ai0;
        this.Q = z;
        this.V = interfaceC0035Ai1;
        this.W = interfaceC6123mk1;
        this.X = c5730lH1;
        this.Y = c8322uy1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C7184qi c7184qiG = AbstractC8255ui.g(10);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ, 6);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    AbstractC6622oc3.a((HF1) ((InterfaceC2232Vl2) this.W).getValue(), new C7185qi0((C5730lH1) this.X, 2), null, c7639sQ, 0);
                    if (((FW1) this.T) != null) {
                        c7639sQ.b0(-1069879305);
                        AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_plobby_have_room, c7639sQ), null, false, c7639sQ, 0, 6);
                        Bb3.f(AbstractC5952m63.i(R.string.toolsui_plobby_go_room, c7639sQ), (InterfaceC0035Ai0) this.U, AbstractC4532go0.l, d.d(c2527Yh1, 1.0f), false, false, a.b(0.0f, 12, 1), c7639sQ, 1576320, 48);
                        c7639sQ.r(false);
                    } else {
                        if (this.Q) {
                            c7639sQ.b0(-1069553185);
                            AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_plobby_unsupported, c7639sQ), null, true, c7639sQ, 384, 2);
                            Bb3.f(AbstractC5952m63.i(R.string.toolsui_plobby_open_friends, c7639sQ), (InterfaceC0035Ai0) this.V, AbstractC4532go0.l, d.d(c2527Yh1, 1.0f), false, false, a.b(0.0f, 12, 1), c7639sQ, 1576320, 48);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-1069198235);
                            List list = IP0.a;
                            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new C7477ro0(String.valueOf(((Number) it.next()).intValue()), null));
                            }
                            List list2 = IP0.a;
                            C8322uy1 c8322uy1 = (C8322uy1) this.Y;
                            int iIndexOf = list2.indexOf(Integer.valueOf(c8322uy1.h()));
                            int i2 = iIndexOf < 0 ? 0 : iIndexOf;
                            c7639sQ.b0(-1419959519);
                            Object objQ = c7639sQ.Q();
                            if (objQ == C6300nQ.a) {
                                objQ = new C0030Ah(6, c8322uy1);
                                c7639sQ.l0(objQ);
                            }
                            c7639sQ.r(false);
                            AbstractC7956tb3.c(arrayList, i2, (InterfaceC0139Bi0) objQ, null, AbstractC0143Bj0.n, c7639sQ, 24968, 8);
                            AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_plobby_size_note, c7639sQ), null, false, c7639sQ, 0, 6);
                            c7639sQ.b0(-1419953956);
                            if (((Boolean) this.R.getValue()).booleanValue()) {
                                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.Y, c7639sQ, 54);
                                int i3 = c7639sQ.P;
                                AB1 ab1N2 = c7639sQ.n();
                                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                InterfaceC5228jQ.g.getClass();
                                C4643hD0 c4643hD1 = C4962iQ.b;
                                if (!z3) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD1);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                                Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                                MP mp2 = C4962iQ.g;
                                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                                    AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                                }
                                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                                AbstractC7956tb3.o(null, c7639sQ, 0);
                                DA2.b(AbstractC5952m63.i(R.string.toolsui_plobby_opening, c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ, 0, 1572864, 65530);
                                z = true;
                                c7639sQ.r(true);
                                z2 = false;
                            } else {
                                z = true;
                                z2 = false;
                            }
                            c7639sQ.r(z2);
                            SF1 sf1 = (SF1) this.S.getValue();
                            if (sf1 != null) {
                                AbstractC9564zb3.d(Th3.i(sf1, c7639sQ), null, true, c7639sQ, 384, 2);
                            }
                            c7639sQ.r(z2);
                        }
                        c7639sQ.r(z);
                    }
                    z = true;
                    c7639sQ.r(z);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
                    C3639dU c3639dU = (C3639dU) ((WU) this.T);
                    boolean z4 = this.Q;
                    AbstractC6905pf3.c(new C2851aX2(z4, c3639dU, (C2628Zg2) this.U, (C2628Zg2) this.V, (C2628Zg2) this.W, (Context) this.X, this.R, this.S, interfaceC6123mk1), null, false, null, null, null, null, null, null, ZF2.m(-1938810288, c7639sQ2, new C0862Ih(z4, 6)), c7639sQ2, 805306368, 510);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RP0(boolean z, C3639dU c3639dU, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, C2628Zg2 c2628Zg4, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.Q = z;
        this.T = c3639dU;
        this.U = c2628Zg2;
        this.V = c2628Zg3;
        this.W = c2628Zg4;
        this.X = context;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
    }
}
