package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: pX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6867pX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C2837aU0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6867pX2(Context context, C2837aU0 c2837aU0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c2837aU0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6867pX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6867pX2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C6599oX2 c6599oX2 = new C6599oX2(this.T, this.U, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c6599oX2, this) == xu) {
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
