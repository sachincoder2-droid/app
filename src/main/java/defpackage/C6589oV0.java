package defpackage;

import java.util.List;

/* JADX INFO: renamed from: oV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6589oV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8732wV0 T;
    public final /* synthetic */ C2487Xx1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6589oV0(C8732wV0 c8732wV0, C2487Xx1 c2487Xx1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8732wV0;
        this.U = c2487Xx1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6589oV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6589oV0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            List list = this.U.p;
            this.S = 1;
            List list2 = C8732wV0.d;
            this.T.getClass();
            obj = AbstractC8746wY2.h(new C5249jV0(list, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
