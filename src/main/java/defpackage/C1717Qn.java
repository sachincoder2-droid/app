package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1717Qn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ CG2 U;
    public final /* synthetic */ C8322uy1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1717Qn(Context context, CG2 cg2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = cg2;
        this.V = c8322uy1;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1717Qn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1717Qn(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1613Pn c1613Pn = new C1613Pn(context, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c1613Pn, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5451kE2 c5451kE2 = (C5451kE2) obj;
        this.V.i(C7398rW2.V.n(context).h().size());
        String strA = c5451kE2.c;
        if (strA == null) {
            strA = this.U.a(new Object[]{String.valueOf(c5451kE2.b)}, R.string.settings_voice_awareness_exported);
        }
        this.W.setValue(strA);
        return UG2.a;
    }
}
