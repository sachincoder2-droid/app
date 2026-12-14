package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ CG2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ List Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN2(Context context, String str, C2628Zg2 c2628Zg2, CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
        this.V = c2628Zg2;
        this.W = cg2;
        this.X = interfaceC6123mk1;
        this.Y = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((NN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new NN2(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objH;
        C8863wz2 c8863wz2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            List list = AbstractC0575Fn0.a;
            this.S = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0367Dn0(4, null, this.T, this.U), this);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objH = obj;
        }
        C0263Cn0 c0263Cn0 = (C0263Cn0) objH;
        this.X.setValue(Boolean.FALSE);
        C7898tN2 c7898tN2 = c0263Cn0.a;
        c0263Cn0.getClass();
        CG2 cg2 = this.W;
        if (c7898tN2 == null) {
            String str = c0263Cn0.c;
            c8863wz2 = new C8863wz2(null, 0.0f, c0263Cn0.b, str == null ? cg2.a(new Object[0], R.string.settings_voice_guardian_fail) : str, null, 112);
        } else if (c7898tN2.d) {
            c8863wz2 = new C8863wz2(c7898tN2.a, c7898tN2.c, c0263Cn0.b, null, c7898tN2.g, null, c0263Cn0.d);
        } else {
            String strA = c7898tN2.f;
            if (AbstractC8011tn2.o(strA)) {
                strA = cg2.a(new Object[0], R.string.settings_voice_guardian_unknown);
            }
            c8863wz2 = new C8863wz2(strA, c7898tN2.c, c0263Cn0.b, "not recognized", null, 80);
        }
        C2628Zg2 c2628Zg2 = this.V;
        c2628Zg2.add(0, c8863wz2);
        while (c2628Zg2.size() > 8) {
            c2628Zg2.remove(AbstractC6820pM.f(c2628Zg2));
        }
        return UG2.a;
    }
}
