package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: z62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9434z62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ S72 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9434z62(S72 s72, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9434z62) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9434z62 c9434z62 = new C9434z62(this.U, interfaceC4174fU);
        c9434z62.T = obj;
        return c9434z62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        S72 s72;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                S72 s73 = this.U;
                C4273fq1 c4273fq1 = PQ.a;
                Context context = s73.a;
                this.T = s73;
                this.S = 1;
                Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new OQ(context, null), this);
                if (objH == xu) {
                    return xu;
                }
                s72 = s73;
                obj = objH;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s72 = (S72) this.T;
                Gg3.i(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                C3809e62 c3809e62 = S72.g;
                s72.z();
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
