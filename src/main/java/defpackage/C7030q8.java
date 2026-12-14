package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: q8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7030q8 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7030q8(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7030q8) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7030q8 c7030q8 = new C7030q8(this.U, interfaceC4174fU);
        c7030q8.T = obj;
        return c7030q8;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.U;
                if (C0675Gm0.f0(context)) {
                    C7833t8 c7833t8 = C7833t8.a;
                    this.S = 1;
                    if (C7833t8.g(3, 12, 0L, this, context, false) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
