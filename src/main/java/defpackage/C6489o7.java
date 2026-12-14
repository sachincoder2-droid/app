package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: o7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6489o7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ G6 T;
    public final /* synthetic */ H7 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6489o7(G6 g6, H7 h7, String str, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = g6;
        this.U = h7;
        this.V = str;
        this.W = z;
        this.X = z2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6489o7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6489o7(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C8359v6 c8359v6;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4682hN c4682hN = this.T.d;
            this.S = 1;
            obj = c4682hN.A(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        EnumC4511gj enumC4511gj = (EnumC4511gj) obj;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.U.r;
        StringBuilder sbM = AbstractC0094Ax.m("ATTEND voice who=", enumC4511gj.name().toLowerCase(Locale.ROOT), " wait_ms=", System.currentTimeMillis() - this.T.a);
        sbM.append(" path=verify");
        interfaceC0139Bi0.k(sbM.toString());
        if (this.U.t0) {
            return UG2.a;
        }
        Set set = AbstractC4779hj.a;
        if (enumC4511gj == EnumC4511gj.Q) {
            H7 h7 = this.U;
            Object obj2 = h7.C;
            String str = this.V;
            synchronized (obj2) {
                h7.W("attendOverheard", str);
                C8359v6 c8359v7 = h7.Y;
                c8359v6 = null;
                if (c8359v7 != null) {
                    if (!AbstractC8606w13.d(c8359v7.a, str)) {
                        c8359v7 = null;
                    }
                    if (c8359v7 != null) {
                        h7.Y = null;
                        c8359v6 = c8359v7;
                    }
                }
            }
            if (c8359v6 != null) {
                this.U.f0(c8359v6, "overheard", "");
            }
            this.U.r.k("ATTEND overheard chars=" + this.V.length() + " via=verify");
        } else {
            H7.P0(this.U, this.V, true, null, true, null, this.W, this.X, null, 148);
        }
        return UG2.a;
    }
}
