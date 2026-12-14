package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: Ej1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0456Ej1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0976Jj1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0456Ej1(C0976Jj1 c0976Jj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0976Jj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0456Ej1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0456Ej1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C0976Jj1 c0976Jj1 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            Map map = C0976Jj1.c;
            S72 s72D = c0976Jj1.d();
            this.S = 1;
            obj = s72D.e(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        ArrayList<C3952ee1> arrayListV = C6630oe1.r.f(c0976Jj1.a).v();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListV, 10));
        for (C3952ee1 c3952ee1 : arrayListV) {
            arrayList.add(new C5547kc0(c3952ee1.a, c3952ee1.b));
        }
        return new C5911ly1(obj, arrayList);
    }
}
