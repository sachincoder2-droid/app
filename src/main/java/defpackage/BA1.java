package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public HA1 T;
    public InterfaceC0555Fi0 U;
    public int V;
    public final /* synthetic */ HA1 W;
    public final /* synthetic */ InterfaceC0555Fi0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BA1(HA1 ha1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = ha1;
        this.X = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BA1(this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        HA1 ha1;
        C0772Hk1 c0772Hk1;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            ha1 = this.W;
            c0772Hk1 = ha1.b;
            this.S = c0772Hk1;
            this.T = ha1;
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
            ha1 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            C9453zA1 c9453zA1A = HA1.a(ha1);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC0555Fi0.j(c9453zA1A, new Long(System.currentTimeMillis()));
            Object obj2 = c5911ly1.O;
            if (((Boolean) c5911ly1.P).booleanValue()) {
                ha1.e(c9453zA1A);
            }
            C2544Yl2 c2544Yl2 = ha1.f;
            Collection collectionValues = c9453zA1A.a.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : collectionValues) {
                if (!((C9185yA1) obj3).m) {
                    arrayList.add(obj3);
                }
            }
            List listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(6));
            c2544Yl2.getClass();
            c2544Yl2.j(null, listK0);
            List list = ha1.h;
            ha1.h = Q50.O;
            return new C5911ly1(obj2, list);
        } finally {
            c0772Hk1.f(null);
        }
    }
}
