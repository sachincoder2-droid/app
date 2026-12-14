package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1925Sn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1925Sn(CG2 cg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1925Sn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1925Sn(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1821Rn c1821Rn = new C1821Rn(this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c1821Rn, this);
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
        String strA = c5451kE2.c;
        if (strA == null) {
            strA = this.T.a(new Object[]{String.valueOf(c5451kE2.b)}, R.string.settings_voice_awareness_dumped);
        }
        this.V.setValue(strA);
        return UG2.a;
    }
}
