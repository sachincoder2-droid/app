package defpackage;

import com.getmaya.android.MayaApplication;

/* JADX INFO: renamed from: y01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9135y01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaApplication U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9135y01(MayaApplication mayaApplication, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaApplication;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9135y01) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9135y01 c9135y01 = new C9135y01(this.U, interfaceC4174fU);
        c9135y01.T = obj;
        return c9135y01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                throw new C6288nN();
            }
            Gg3.i(obj);
            MayaApplication mayaApplication = this.U;
            C2544Yl2 c2544Yl2 = WM0.w.v(mayaApplication).g;
            C8488vb c8488vb = new C8488vb(mayaApplication, 5);
            this.S = 1;
            c2544Yl2.b(c8488vb, this);
            return xu;
        } catch (Throwable unused) {
            return UG2.a;
        }
    }
}
