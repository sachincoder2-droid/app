package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: jv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5362jv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5362jv0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5362jv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5362jv0 c5362jv0 = new C5362jv0(interfaceC4174fU, this.V, this.W, this.U);
        c5362jv0.T = obj;
        return c5362jv0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.U;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C5094iv0 c5094iv0 = new C5094iv0(context, null);
                this.S = 1;
                obj = AbstractC5030if3.h(executorC8203uX, c5094iv0, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        this.V.setValue(Boolean.FALSE);
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        interfaceC6123mk1.setValue(Integer.valueOf(Ve3.b(interfaceC6123mk1) + 1));
        return UG2.a;
    }
}
