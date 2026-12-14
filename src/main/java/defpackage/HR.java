package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class HR extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8179uR T;
    public final /* synthetic */ C8715wR U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ Context Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HR(C8179uR c8179uR, C8715wR c8715wR, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8179uR;
        this.U = c8715wR;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HR) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new HR(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objA;
        Throwable thA;
        Object obj2;
        XU xu = XU.O;
        int i = this.S;
        C8715wR c8715wR = this.U;
        C8179uR c8179uR = this.T;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        InterfaceC6123mk1 interfaceC6123mk3 = this.V;
        OU1 ou1 = null;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                objA = ((OU1) obj).O;
            }
            ou1 = new OU1(objA);
            if (ou1 != null) {
                obj2 = ou1.O;
                if (!(obj2 instanceof NU1)) {
                    C3762dw2 c3762dw2 = (C3762dw2) obj2;
                    c8179uR.k(c8715wR.a, "chat_id", c3762dw2.a);
                    String str = c8715wR.a;
                    String str2 = c3762dw2.b;
                    c8179uR.k(str, "chat_name", str2);
                    interfaceC6123mk1.setValue(AbstractC8765wc3.h(this.Y, R.string.shell_conn_messages_will_go, str2));
                }
            }
            if (ou1 != null && (thA = OU1.a(ou1.O)) != null) {
                interfaceC6123mk2.setValue(thA.getMessage());
            }
            AbstractC5312ji3.l(interfaceC6123mk3, false);
            return UG2.a;
        }
        Gg3.i(obj);
        AbstractC5312ji3.l(interfaceC6123mk3, true);
        interfaceC6123mk2.setValue(null);
        interfaceC6123mk1.setValue(null);
        String str3 = c8715wR.a;
        this.S = 1;
        obj = c8179uR.a(str3, this);
        if (obj == xu) {
            return xu;
        }
        String str4 = (String) obj;
        if (str4 != null) {
            C4566gw2 c4566gw2 = C4566gw2.a;
            this.S = 2;
            objA = c4566gw2.a(str4, this);
            if (objA == xu) {
                return xu;
            }
            ou1 = new OU1(objA);
        }
        if (ou1 != null) {
            obj2 = ou1.O;
            if (!(obj2 instanceof NU1)) {
                C3762dw2 c3762dw3 = (C3762dw2) obj2;
                c8179uR.k(c8715wR.a, "chat_id", c3762dw3.a);
                String str5 = c8715wR.a;
                String str6 = c3762dw3.b;
                c8179uR.k(str5, "chat_name", str6);
                interfaceC6123mk1.setValue(AbstractC8765wc3.h(this.Y, R.string.shell_conn_messages_will_go, str6));
            }
        }
        if (ou1 != null) {
            interfaceC6123mk2.setValue(thA.getMessage());
        }
        AbstractC5312ji3.l(interfaceC6123mk3, false);
        return UG2.a;
    }
}
