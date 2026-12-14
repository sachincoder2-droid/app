package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class CN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ C5911ly1 U;
    public final /* synthetic */ CG2 V;
    public final /* synthetic */ C2628Zg2 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ C2628Zg2 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CN2(VN2 vn2, C5911ly1 c5911ly1, CG2 cg2, C2628Zg2 c2628Zg2, Context context, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = vn2;
        this.U = c5911ly1;
        this.V = cg2;
        this.W = c2628Zg2;
        this.X = context;
        this.Y = c2628Zg3;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = interfaceC6123mk4;
        this.d0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CN2((VN2) this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strA;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            BN2 bn2 = new BN2(this.U, this.X, this.W, this.Y, this.Z, this.a0, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, bn2, this);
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
        boolean z = abstractC0055An0 instanceof C9349yn0;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
        C2628Zg2 c2628Zg2 = this.W;
        CG2 cg2 = this.V;
        if (z) {
            if (this.U != null) {
                strA = cg2.a(new Object[]{String.valueOf(c2628Zg2.size()), ((C9349yn0) abstractC0055An0).a}, R.string.settings_voice_enroll_added);
            } else {
                C9349yn0 c9349yn0 = (C9349yn0) abstractC0055An0;
                strA = cg2.a(new Object[]{c9349yn0.a, Bf3.o(cg2, c9349yn0.b), String.valueOf(c2628Zg2.size())}, R.string.settings_voice_enroll_saved);
            }
            interfaceC0139Bi0.k(strA);
        } else if (abstractC0055An0 instanceof C9081xn0) {
            interfaceC0139Bi0.k(cg2.a(new Object[]{((C9081xn0) abstractC0055An0).a, String.valueOf(c2628Zg2.size())}, R.string.settings_voice_enroll_joined));
        } else {
            boolean z2 = abstractC0055An0 instanceof C9617zn0;
            InterfaceC6123mk1 interfaceC6123mk1 = this.b0;
            if (z2) {
                Bf3.g(interfaceC6123mk1, false);
                this.c0.setValue((C9617zn0) abstractC0055An0);
            } else if (abstractC0055An0 instanceof C8813wn0) {
                Bf3.g(interfaceC6123mk1, false);
                this.d0.setValue(String.valueOf(((C8813wn0) abstractC0055An0).a));
            }
        }
        return UG2.a;
    }
}
