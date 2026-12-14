package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class FN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ CG2 U;
    public final /* synthetic */ C9617zn0 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ C2628Zg2 Y;
    public final /* synthetic */ C2628Zg2 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FN2(VN2 vn2, CG2 cg2, C9617zn0 c9617zn0, InterfaceC6123mk1 interfaceC6123mk1, Context context, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = vn2;
        this.U = cg2;
        this.V = c9617zn0;
        this.W = interfaceC6123mk1;
        this.X = context;
        this.Y = c2628Zg2;
        this.Z = c2628Zg3;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((FN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new FN2((VN2) this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0((String) this.W.getValue()).toString();
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            EN2 en2 = new EN2(this.X, string, this.Y, this.Z, this.a0, this.V, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, en2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC0055An0 abstractC0055An0 = (AbstractC0055An0) obj;
        if (abstractC0055An0 instanceof C9349yn0) {
            this.T.k(this.U.a(new Object[]{((C9349yn0) abstractC0055An0).a, this.V.a}, R.string.settings_voice_enroll_twin_kept));
        } else {
            boolean z = abstractC0055An0 instanceof C8813wn0;
            InterfaceC6123mk1 interfaceC6123mk1 = this.b0;
            if (z) {
                Bf3.g(interfaceC6123mk1, false);
                this.c0.setValue(((C8813wn0) abstractC0055An0).a);
            } else {
                Bf3.g(interfaceC6123mk1, false);
            }
        }
        return UG2.a;
    }
}
