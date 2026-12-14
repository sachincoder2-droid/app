package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5655l1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C8322uy1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5655l1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5655l1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5655l1(interfaceC4174fU, this.U, this.V, this.W, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            C3775e c3775e = C3775e.a;
            Context context = this.T;
            if (C3775e.l(context) == EnumC6721p.Q && context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C5381k(null, context, "page"), this);
                if (obj == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        if (((Boolean) obj).booleanValue()) {
            this.V.setValue(new Integer(R.string.a11y_result_fixed));
        }
        interfaceC6123mk1.setValue(Boolean.FALSE);
        AbstractC6494o8.o(1, this.W);
        return UG2.a;
    }
}
