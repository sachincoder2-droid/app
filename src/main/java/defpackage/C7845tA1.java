package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: tA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7845tA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7845tA1(C5124j2 c5124j2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7845tA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7845tA1(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objG;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0((String) this.V.getValue()).toString();
            this.S = 1;
            objG = this.T.g(string, this);
            if (objG == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objG = ((OU1) obj).O;
        }
        Ma3.c(this.W, false);
        Q1 q1 = (Q1) (objG instanceof NU1 ? null : objG);
        Context context = this.U;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        if (q1 == null) {
            interfaceC6123mk1.setValue(Ma3.k(objG, AbstractC8765wc3.h(context, R.string.toolsui_pc_couldnt_reach, new Object[0])));
        } else if (q1.a) {
            this.Y.setValue(Boolean.TRUE);
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.toolsui_pc_code_sent, String.valueOf(q1.b / 60)));
        } else {
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.toolsui_pc_reset_not_setup, new Object[0]));
        }
        return UG2.a;
    }
}
