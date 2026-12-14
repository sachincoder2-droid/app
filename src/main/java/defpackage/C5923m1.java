package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5923m1 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5923m1(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C5923m1(this.U, this.V, interfaceC4174fU, 0).u(UG2.a);
            default:
                return new C5923m1(this.U, this.V, interfaceC4174fU, 1).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        Context context = this.U;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C5917m(context, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    interfaceC6123mk1.setValue(new Integer(R.string.a11y_result_turned_off));
                    return ug2;
                }
                interfaceC6123mk1.setValue(new Integer(R.string.a11y_result_turn_off_failed));
                C3775e c3775e = C3775e.a;
                C3775e.j(context);
                return ug2;
            default:
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C6185n(context, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    interfaceC6123mk1.setValue(new Integer(R.string.a11y_result_turned_on));
                    return ug2;
                }
                C3775e c3775e2 = C3775e.a;
                C3775e.j(context);
                return ug2;
        }
    }
}
