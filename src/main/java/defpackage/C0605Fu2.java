package defpackage;

import com.getmaya.android.tapsend.TapSendActivity;
import java.util.Set;

/* JADX INFO: renamed from: Fu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0605Fu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ TapSendActivity T;
    public final /* synthetic */ C4562gv2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0605Fu2(TapSendActivity tapSendActivity, C4562gv2 c4562gv2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = tapSendActivity;
        this.U = c4562gv2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0605Fu2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0605Fu2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        TapSendActivity tapSendActivity = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0501Eu2 c0501Eu2 = new C0501Eu2(tapSendActivity, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c0501Eu2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (obj == null) {
            Set set = TapSendActivity.n0;
            if (AbstractC2894ag3.b(tapSendActivity.l().c.O.getValue(), this.U)) {
                tapSendActivity.l().h();
            }
        }
        return UG2.a;
    }
}
