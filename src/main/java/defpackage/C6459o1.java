package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6459o1 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S = 1;
    public InterfaceC6123mk1 T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6459o1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(1, interfaceC4174fU);
        this.V = context;
        this.T = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C6459o1(interfaceC4174fU, this.T, this.W, this.V).u(UG2.a);
            default:
                return new C6459o1(interfaceC4174fU, this.W, this.V).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Integer num;
        UG2 ug2 = UG2.a;
        Context context = this.V;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                int i = this.U;
                if (i == 0) {
                    Gg3.i(obj);
                    if (!((Boolean) this.T.getValue()).booleanValue()) {
                        C3775e c3775e = C3775e.a;
                        C3775e.j(context);
                        return ug2;
                    }
                    this.U = 1;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C5381k(null, context, "button"), this);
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
                    interfaceC6123mk1.setValue(new Integer(R.string.a11y_result_fixed));
                    return ug2;
                }
                interfaceC6123mk1.setValue(new Integer(R.string.a11y_result_fix_failed));
                C3775e c3775e2 = C3775e.a;
                C3775e.j(context);
                return ug2;
            default:
                int i2 = this.U;
                if (i2 == 0) {
                    Gg3.i(obj);
                    this.T = interfaceC6123mk1;
                    this.U = 1;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C4847i(context, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC6123mk1 = this.T;
                    Gg3.i(obj);
                }
                int iOrdinal = ((EnumC4579h) obj).ordinal();
                if (iOrdinal == 0) {
                    num = new Integer(R.string.a11y_root_granted);
                } else if (iOrdinal == 1) {
                    num = new Integer(R.string.a11y_root_none);
                } else if (iOrdinal == 2) {
                    num = new Integer(R.string.a11y_root_refused);
                } else {
                    if (iOrdinal != 3) {
                        throw new C6288nN();
                    }
                    num = new Integer(R.string.a11y_root_timeout);
                }
                interfaceC6123mk1.setValue(num);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6459o1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(1, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
    }
}
