package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class W71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W71(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((W71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new W71(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2020Tk2 c2020Tk2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2203Ve1 c2203Ve1E = C2203Ve1.o.e(this.T);
            C7701se1 c7701se1 = C7701se1.a;
            C1887Sd1 c1887Sd1 = C1887Sd1.o;
            if (c1887Sd1.i.get() && (c2020Tk2 = c1887Sd1.k) != null) {
                c2020Tk2.g(null);
            }
            c2203Ve1E.k.r();
            this.S = 1;
            if (c2203Ve1E.o(this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            ((OU1) obj).getClass();
        }
        return UG2.a;
    }
}
