package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Er1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0488Er1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ S60 V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0488Er1(Context context, S60 s60, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = s60;
        this.W = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0488Er1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0488Er1 c0488Er1 = new C0488Er1(this.U, this.V, this.W, interfaceC4174fU);
        c0488Er1.T = obj;
        return c0488Er1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        SD0 sd0;
        Throwable th;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f((WU) this.T, null, 0, new C0384Dr1(this.U, this.W, null), 3);
            try {
                C8770wd3 c8770wd3 = C8770wd3.Y;
                Context context = this.U;
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                S60 s60 = this.V;
                Object obj2 = this.W;
                this.T = c2020Tk2F;
                this.S = 1;
                Object objT = c8770wd3.t(context, c7345rJ1, s60, obj2, this);
                if (objT == xu) {
                    return xu;
                }
                sd0 = c2020Tk2F;
                obj = objT;
            } catch (Throwable th2) {
                sd0 = c2020Tk2F;
                th = th2;
                sd0.g(null);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sd0 = (SD0) this.T;
            try {
                Gg3.i(obj);
            } catch (Throwable th3) {
                th = th3;
                sd0.g(null);
                throw th;
            }
        }
        InterfaceC8830wr1 interfaceC8830wr1 = (InterfaceC8830wr1) obj;
        sd0.g(null);
        return interfaceC8830wr1;
    }
}
