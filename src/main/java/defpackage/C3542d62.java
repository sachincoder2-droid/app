package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: d62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3542d62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3542d62(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3542d62) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3542d62 c3542d62 = new C3542d62(this.U, interfaceC4174fU);
        c3542d62.T = obj;
        return c3542d62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C3809e62 c3809e62 = S72.g;
                Context context = this.U;
                InterfaceC9308ye0 interfaceC9308ye0A = AbstractC7301r83.a(((InterfaceC6324nW) C3809e62.a(c3809e62, context).P).d(), -1);
                C7193qk c7193qk = new C7193qk(context, 2);
                this.S = 1;
                if (interfaceC9308ye0A.b(c7193qk, this) == xu) {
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
        return UG2.a;
    }
}
