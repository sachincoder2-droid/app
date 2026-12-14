package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: rk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7460rk extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7460rk(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C7460rk) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7460rk c7460rk = new C7460rk(this.U, interfaceC4174fU);
        c7460rk.T = obj;
        return c7460rk;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        WU wu = (WU) this.T;
        C2544Yl2 c2544Yl2 = C7833t8.c;
        C7193qk c7193qk = new C7193qk(wu, this.U);
        this.S = 1;
        c2544Yl2.b(c7193qk, this);
        return xu;
    }
}
