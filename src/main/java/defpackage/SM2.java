package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SM2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, Context context) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6123mk1;
        this.U = context;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((SM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Y;
        return new SM2(interfaceC4174fU, this.T, this.V, this.W, interfaceC6123mk1, interfaceC6123mk2, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            ArrayList arrayList = AbstractC6827pN2.a;
            this.X.setValue(Boolean.FALSE);
            this.Y.setValue((List) obj);
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        obj = AbstractC6827pN2.j(this, this.T, this.U);
        if (obj == xu) {
            return xu;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        RM2 rm2 = new RM2((String) obj, this.V, this.W, null);
        this.S = 2;
        obj = AbstractC5030if3.h(executorC8203uX, rm2, this);
        if (obj == xu) {
            return xu;
        }
        ArrayList arrayList2 = AbstractC6827pN2.a;
        this.X.setValue(Boolean.FALSE);
        this.Y.setValue((List) obj);
        return UG2.a;
    }
}
