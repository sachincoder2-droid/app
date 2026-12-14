package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: dK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3601dK1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0555Fi0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3601dK1(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3601dK1) r((InterfaceC4174fU) obj2, (C3179bk1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3601dK1 c3601dK1 = new C3601dK1(this.U, interfaceC4174fU);
        c3601dK1.T = obj;
        return c3601dK1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C3179bk1 c3179bk1 = (C3179bk1) this.T;
            Gg3.i(obj);
            return c3179bk1;
        }
        Gg3.i(obj);
        C3179bk1 c3179bk2 = new C3179bk1(new LinkedHashMap(((C3179bk1) this.T).a()), false);
        this.T = c3179bk2;
        this.S = 1;
        return this.U.j(c3179bk2, this) == xu ? xu : c3179bk2;
    }
}
