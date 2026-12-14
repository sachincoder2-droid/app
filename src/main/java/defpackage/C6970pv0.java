package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: pv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6970pv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6970pv0(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, Context context, Object obj, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = interfaceC0035Ai0;
        this.W = context;
        this.X = obj;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6970pv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6970pv0 c6970pv0 = new C6970pv0(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c6970pv0.T = obj;
        return c6970pv0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.W;
                Object obj2 = this.X;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C6702ov0 c6702ov0 = new C6702ov0(context, obj2, null);
                this.S = 1;
                obj = AbstractC5030if3.h(executorC8203uX, c6702ov0, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (InterfaceC8830wr1) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new C7758sr1("cancelled", null);
        }
        InterfaceC8830wr1 interfaceC8830wr1 = (InterfaceC8830wr1) nu1;
        this.Y.setValue(interfaceC8830wr1);
        this.Z.setValue(Boolean.FALSE);
        InterfaceC6123mk1 interfaceC6123mk1 = this.a0;
        interfaceC6123mk1.setValue(Integer.valueOf(Ve3.b(interfaceC6123mk1) + 1));
        if (((interfaceC8830wr1 instanceof C8562vr1) || (interfaceC8830wr1 instanceof C8026tr1)) && this.U) {
            this.V.a();
        }
        return UG2.a;
    }
}
