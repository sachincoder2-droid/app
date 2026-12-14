package defpackage;

import java.util.List;

/* JADX INFO: renamed from: jW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5252jW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5252jW(List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5252jW) r((InterfaceC4174fU) obj2, (C7128qW) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5252jW c5252jW = new C5252jW(this.U, interfaceC4174fU);
        c5252jW.T = obj;
        return c5252jW;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C7128qW c7128qW = (C7128qW) this.T;
            this.S = 1;
            if (C7191qj1.g(this.U, c7128qW, this) == xu) {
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
