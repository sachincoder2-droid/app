package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Nn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1405Nn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C8322uy1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1405Nn(CG2 cg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = c8322uy1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1405Nn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1405Nn(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1301Mn c1301Mn = new C1301Mn(this.U, this.V, this.W, this.X, this.Y, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c1301Mn, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C3375cV c3375cV = (C3375cV) obj;
        this.Z.setValue(Boolean.FALSE);
        String strA = c3375cV.g;
        if (strA == null) {
            strA = this.T.a(new Object[]{String.valueOf(c3375cV.a), String.valueOf(c3375cV.b), String.valueOf(c3375cV.c), String.valueOf(c3375cV.d), String.valueOf(c3375cV.e)}, R.string.settings_voice_awareness_replay_result);
        }
        this.a0.setValue(strA);
        return UG2.a;
    }
}
