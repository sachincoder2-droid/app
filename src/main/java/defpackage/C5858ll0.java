package defpackage;

import android.content.Context;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: ll0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5858ll0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ OE1 V;
    public final /* synthetic */ ZoneId W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5858ll0(Context context, OE1 oe1, ZoneId zoneId, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = oe1;
        this.W = zoneId;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5858ll0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5858ll0(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5590kl0 c5590kl0 = new C5590kl0(this.U, this.V, this.W, null);
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c5590kl0, this);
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
        DateTimeFormatter dateTimeFormatter = AbstractC6394nl0.a;
        interfaceC6123mk1.setValue((C6930pl0) obj);
        return UG2.a;
    }
}
