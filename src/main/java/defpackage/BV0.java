package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ C3644dV0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BV0(C3644dV0 c3644dV0, String str, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3644dV0;
        this.V = str;
        this.W = context;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BV0(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        String str = this.V;
        InterfaceC6123mk1 interfaceC6123mk2 = this.X;
        if (i == 0) {
            Gg3.i(obj);
            this.S = interfaceC6123mk2;
            this.T = 1;
            C4273fq1 c4273fq1 = C3644dV0.a;
            obj = this.U.i(6, this, str);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((List) obj);
        this.Y.setValue(Boolean.FALSE);
        if (((List) interfaceC6123mk2.getValue()).isEmpty()) {
            this.Z.setValue(AbstractC8765wc3.h(this.W, R.string.toolsui_market_no_match, str));
        }
        return UG2.a;
    }
}
