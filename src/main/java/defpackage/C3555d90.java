package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: d90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3555d90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3555d90(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3555d90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3555d90(interfaceC4174fU, this.V, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3287c90 c3287c90 = new C3287c90(this.U, null);
            InterfaceC6123mk1 interfaceC6123mk2 = this.V;
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c3287c90, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((List) obj);
        return UG2.a;
    }
}
