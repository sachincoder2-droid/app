package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: Kn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1097Kn2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0265Cn2 S;
    public String T;
    public String U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C2240Vn2 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1097Kn2(C2240Vn2 c2240Vn2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c2240Vn2;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1097Kn2) r((InterfaceC4174fU) obj2, (C0265Cn2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1097Kn2 c1097Kn2 = new C1097Kn2(this.X, this.Y, this.Z, interfaceC4174fU);
        c1097Kn2.W = obj;
        return c1097Kn2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0265Cn2 c0265Cn2;
        C2240Vn2 c2240Vn2;
        String str;
        Object obj2;
        String str2;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            c0265Cn2 = (C0265Cn2) this.W;
            c2240Vn2 = this.X;
            str = this.Y;
            String str3 = this.Z;
            this.W = c2240Vn2;
            this.S = c0265Cn2;
            this.T = str;
            this.U = str3;
            this.V = 1;
            QE1 qe1 = (QE1) this.P.N(QE1.Q);
            obj2 = qe1 != null ? qe1.P : null;
            if (obj2 == xu) {
                return xu;
            }
            str2 = str3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = this.U;
            str = this.T;
            c0265Cn2 = this.S;
            c2240Vn2 = (C2240Vn2) this.W;
            Gg3.i(obj);
            obj2 = obj;
        }
        String str4 = (String) obj2;
        HashMap map = C2240Vn2.d;
        String strH = c2240Vn2.h(c0265Cn2);
        if (c0265Cn2.c()) {
            KE1 ke1 = new KE1(5, str4, 16384, 56);
            return new C0681Gn2(ke1.a(str, str2), ke1.g);
        }
        if (c0265Cn2.b()) {
            C7461rk0 c7461rk0 = new C7461rk0(strH, C2240Vn2.j(c2240Vn2, c0265Cn2), 32768, true, false, 48);
            return new C0681Gn2(c7461rk0.c(str, str2), c7461rk0.h, c7461rk0.i, c7461rk0.j, c7461rk0.k, c7461rk0.l);
        }
        if (c0265Cn2.a()) {
            C2197Vd c2197Vd = new C2197Vd(16384, strH, c0265Cn2.e, true);
            return new C0681Gn2(c2197Vd.a(str, str2), c2197Vd.e);
        }
        C1394Nk0 c1394Nk0 = new C1394Nk0(strH, c0265Cn2.c, c0265Cn2.e, c0265Cn2.b, (Integer) 16384, true);
        return new C0681Gn2(c1394Nk0.a(str, str2), c1394Nk0.a);
    }
}
