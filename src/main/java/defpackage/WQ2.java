package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class WQ2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public C8289uq0 T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQ2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WQ2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WQ2(interfaceC4174fU, this.W, this.X, this.V);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8289uq0 c8289uq0;
        InterfaceC6123mk1 interfaceC6123mk1;
        RQ2 rq2;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            if (!((Boolean) this.W.getValue()).booleanValue()) {
                C8289uq0 c8289uq1 = C8289uq0.p0;
                OQ2 oq2 = OQ2.a;
                InterfaceC6123mk1 interfaceC6123mk2 = this.X;
                this.S = interfaceC6123mk2;
                this.T = c8289uq1;
                this.U = 1;
                Object objE = oq2.e(this.V, this);
                if (objE == xu) {
                    return xu;
                }
                c8289uq0 = c8289uq1;
                obj = objE;
                interfaceC6123mk1 = interfaceC6123mk2;
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8289uq0 = this.T;
        interfaceC6123mk1 = this.S;
        Gg3.i(obj);
        SQ2 sq2 = (SQ2) obj;
        c8289uq0.getClass();
        RQ2 rq3 = RQ2.O;
        RQ2 rq4 = sq2.a;
        char c = 1;
        if (rq4 != rq3 && (rq2 = sq2.b) != rq3) {
            if (sq2.c <= 0) {
                c = 3;
            } else {
                RQ2 rq5 = RQ2.R;
                if (rq4 != rq5 && rq2 != rq5) {
                    c = 2;
                }
            }
        }
        interfaceC6123mk1.setValue(Boolean.valueOf(c != 3));
        return UG2.a;
    }
}
