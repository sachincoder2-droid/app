package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ej2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3978ej2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2628Zg2 T;
    public final /* synthetic */ C6887pc0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3978ej2(C2628Zg2 c2628Zg2, C6887pc0 c6887pc0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2628Zg2;
        this.U = c6887pc0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3978ej2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3978ej2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3711dj2 c3711dj2 = new C3711dj2(this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c3711dj2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2628Zg2 c2628Zg2 = this.T;
        c2628Zg2.clear();
        c2628Zg2.addAll((List) obj);
        return UG2.a;
    }
}
