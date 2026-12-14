package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5885ls extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5885ls(Context context, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5885ls) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5885ls(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context context;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            Context applicationContext = this.U.getApplicationContext();
            if (!S72.g.d(applicationContext).r()) {
                return "";
            }
            C7833t8 c7833t8 = C7833t8.a;
            this.S = applicationContext;
            this.T = 1;
            Object objG = C7833t8.g(this.V, 12, 0L, this, applicationContext, false);
            if (objG == xu) {
                return xu;
            }
            context = applicationContext;
            obj = objG;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.S;
            Gg3.i(obj);
        }
        AbstractC4495gf3 abstractC4495gf3W = H53.w(context, (AH2) obj);
        C8028ts c8028ts = abstractC4495gf3W instanceof C8028ts ? (C8028ts) abstractC4495gf3W : null;
        String str = c8028ts != null ? c8028ts.a : null;
        return str == null ? "" : str;
    }
}
