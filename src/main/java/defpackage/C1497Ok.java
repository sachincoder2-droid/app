package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1497Ok extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public InterfaceC6123mk1 T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1497Ok(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1497Ok) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1497Ok(interfaceC4174fU, this.W, this.X, this.V);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long j;
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1393Nk c1393Nk = new C1393Nk(this.V, jCurrentTimeMillis, null);
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            this.T = interfaceC6123mk2;
            this.S = jCurrentTimeMillis;
            this.U = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c1393Nk, this);
            if (obj == xu) {
                return xu;
            }
            j = jCurrentTimeMillis;
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.S;
            interfaceC6123mk1 = this.T;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((C2244Vo2) obj);
        this.X.setValue(Long.valueOf(j));
        return UG2.a;
    }
}
