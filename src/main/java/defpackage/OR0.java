package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ FT0 X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OR0(List list, int i, int i2, FT0 ft0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = list;
        this.V = i;
        this.W = i2;
        this.X = ft0;
        this.Y = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OR0) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        OR0 or0 = new OR0(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
        or0.T = obj;
        return or0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C1941Sr c1941Sr = new C1941Sr(this.U, this.V, c3738dq2, this.W, this.X, this.Y);
            this.S = 1;
            if (AbstractC4286ft2.d(c3738dq2, null, c1941Sr, this, 7) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
