package defpackage;

import java.util.List;

/* JADX INFO: renamed from: xZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9015xZ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9283yZ T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9015xZ(C9283yZ c9283yZ, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9283yZ;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9015xZ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9015xZ(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List listQ0;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(1500L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C9283yZ c9283yZ = this.T;
        synchronized (c9283yZ.i) {
            listQ0 = AbstractC6552oM.q0(c9283yZ.i);
            c9283yZ.i.clear();
        }
        if (!listQ0.isEmpty()) {
            this.T.d.k(listQ0);
        }
        return UG2.a;
    }
}
