package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: yS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9255yS extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9255yS(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = context;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9255yS) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Context context = this.W;
        return new C9255yS(interfaceC4174fU, this.U, this.V, this.X, context);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            if (!((Boolean) this.U.getValue()).booleanValue()) {
                return ug2;
            }
            interfaceC6123mk2.setValue(Boolean.TRUE);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C8987xS c8987xS = new C8987xS(this.W, null);
            InterfaceC6123mk1 interfaceC6123mk3 = this.X;
            this.S = interfaceC6123mk3;
            this.T = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c8987xS, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((List) obj);
        interfaceC6123mk2.setValue(Boolean.FALSE);
        return ug2;
    }
}
