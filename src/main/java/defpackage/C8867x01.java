package defpackage;

import com.getmaya.android.MayaApplication;

/* JADX INFO: renamed from: x01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8867x01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaApplication U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8867x01(MayaApplication mayaApplication, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaApplication;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8867x01) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8867x01 c8867x01 = new C8867x01(this.U, interfaceC4174fU);
        c8867x01.T = obj;
        return c8867x01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                MayaApplication mayaApplication = this.U;
                Ki3 ki3 = Ki3.V;
                this.S = 1;
                if (ki3.g(mayaApplication, this) == xu) {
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
