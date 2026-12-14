package defpackage;

import android.content.Context;
import org.json.JSONException;

/* JADX INFO: renamed from: Ib2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0841Ib2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C7955tb2 U;
    public final /* synthetic */ C4410gM V;
    public final /* synthetic */ C3671db2 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ C8322uy1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0841Ib2(Context context, C7955tb2 c7955tb2, C4410gM c4410gM, C3671db2 c3671db2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c7955tb2;
        this.V = c4410gM;
        this.W = c3671db2;
        this.X = interfaceC0035Ai0;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0841Ib2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0841Ib2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.W.a;
            this.S = 1;
            obj = AbstractC1984Tb2.l(context, this.U, this.V, str, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
        this.Y.setValue(Boolean.FALSE);
        this.Z.setValue(null);
        AbstractC1984Tb2.g(context, (String) obj);
        this.X.a();
        C8322uy1 c8322uy1 = this.a0;
        AbstractC1984Tb2.f(c8322uy1.h() + 1, c8322uy1);
        return UG2.a;
    }
}
