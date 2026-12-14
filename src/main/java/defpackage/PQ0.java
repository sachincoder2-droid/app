package defpackage;

import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
public final class PQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ QQ0 T;
    public final /* synthetic */ Location U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PQ0(QQ0 qq0, Location location, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = qq0;
        this.U = location;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new PQ0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            OQ0 oq0 = new OQ0(this.T, this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, oq0, this);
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
