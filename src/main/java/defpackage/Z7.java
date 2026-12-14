package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class Z7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ int V;
    public final /* synthetic */ long W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z7(int i, long j, InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = i;
        this.W = j;
        this.X = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Z7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        long j = this.W;
        boolean z = this.X;
        return new Z7(this.V, j, interfaceC4174fU, this.U, z);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context applicationContext;
        Context context;
        String str;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Context context2 = this.S;
                Gg3.i(obj);
                applicationContext = context2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = this.S;
                Gg3.i(obj);
            }
            applicationContext = context;
            str = AbstractC8646w93.c(applicationContext).h;
            if (str.equals("hunter_local") || str.equals("hunter")) {
                C4545gr1 c4545gr1 = C4545gr1.a;
                C4545gr1.h(applicationContext);
            }
            return C0675Gm0.u(4, applicationContext, this.X);
        }
        Gg3.i(obj);
        applicationContext = this.U.getApplicationContext();
        if (C0675Gm0.f0(applicationContext)) {
            C7833t8 c7833t8 = C7833t8.a;
            this.S = applicationContext;
            this.T = 1;
            if (C7833t8.g(this.V, 4, this.W, this, applicationContext, false) == xu) {
                return xu;
            }
        }
        str = AbstractC8646w93.c(applicationContext).h;
        if (str.equals("hunter_local")) {
            C4545gr1 c4545gr2 = C4545gr1.a;
            C4545gr1.h(applicationContext);
        } else {
            C4545gr1 c4545gr3 = C4545gr1.a;
            C4545gr1.h(applicationContext);
        }
        return C0675Gm0.u(4, applicationContext, this.X);
        if (AbstractC8646w93.d(applicationContext)) {
            C8933xE1 c8933xE1 = C8933xE1.a;
            this.S = applicationContext;
            this.T = 2;
            if (AbstractC5030if3.h(AbstractC5651l00.b, new C8397vE1(applicationContext, null), this) == xu) {
                return xu;
            }
            context = applicationContext;
            applicationContext = context;
        }
        str = AbstractC8646w93.c(applicationContext).h;
        if (str.equals("hunter_local")) {
            C4545gr1 c4545gr4 = C4545gr1.a;
            C4545gr1.h(applicationContext);
        } else {
            C4545gr1 c4545gr5 = C4545gr1.a;
            C4545gr1.h(applicationContext);
        }
        return C0675Gm0.u(4, applicationContext, this.X);
    }
}
