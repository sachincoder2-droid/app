package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: Mz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1351Mz1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C5434kA1 T;
    public InterfaceC0555Fi0 U;
    public int V;
    public final /* synthetic */ C5434kA1 W;
    public final /* synthetic */ InterfaceC0555Fi0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1351Mz1(C5434kA1 c5434kA1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c5434kA1;
        this.X = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1351Mz1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1351Mz1(this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5434kA1 c5434kA1;
        C0772Hk1 c0772Hk1;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            c5434kA1 = this.W;
            c0772Hk1 = c5434kA1.c;
            this.S = c0772Hk1;
            this.T = c5434kA1;
            InterfaceC0555Fi0 interfaceC0555Fi1 = this.X;
            this.U = interfaceC0555Fi1;
            this.V = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            interfaceC0555Fi0 = interfaceC0555Fi1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0555Fi0 = this.U;
            c5434kA1 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            LA1 la1C = C5434kA1.c(c5434kA1);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC0555Fi0.j(la1C, new Long(System.currentTimeMillis()));
            Object obj2 = c5911ly1.O;
            if (((Boolean) c5911ly1.P).booleanValue()) {
                c5434kA1.B(la1C);
            }
            C2544Yl2 c2544Yl2 = c5434kA1.i;
            Collection collectionValues = la1C.a.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : collectionValues) {
                if (!((KA1) obj3).v) {
                    arrayList.add(obj3);
                }
            }
            List listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(8));
            c2544Yl2.getClass();
            c2544Yl2.j(null, listK0);
            return obj2;
        } finally {
            c0772Hk1.f(null);
        }
    }
}
