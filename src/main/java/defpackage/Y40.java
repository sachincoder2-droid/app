package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class Y40 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ T40 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y40(T40 t40, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = t40;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y40) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y40(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5911ly1 c5911ly1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2659Zo1 c2659Zo1 = new C2659Zo1(this.T.a(), 5);
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1788Re2(c2659Zo1, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC1580Pe2 abstractC1580Pe2 = (AbstractC1580Pe2) obj;
        if (abstractC1580Pe2 instanceof C1476Oe2) {
            c5911ly1 = new C5911ly1(Boolean.TRUE, AbstractC8765wc3.h(this.U, R.string.settings_safety_email_check_ok, new Object[0]));
        } else {
            if (!(abstractC1580Pe2 instanceof C1372Ne2)) {
                throw new C6288nN();
            }
            c5911ly1 = new C5911ly1(Boolean.FALSE, ((C1372Ne2) abstractC1580Pe2).a);
        }
        this.V.setValue(c5911ly1);
        this.W.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
