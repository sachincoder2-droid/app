package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class AG2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AG2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AG2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        AG2 ag2 = new AG2(this.U, interfaceC4174fU);
        ag2.T = obj;
        return ag2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                S72 s72D = S72.g.d(this.U);
                this.T = wu;
                this.S = 1;
                obj = s72D.v(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (String) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str == null) {
            return UG2.a;
        }
        Object obj2 = BG2.a;
        Context context = this.U;
        synchronized (obj2) {
            if (BG2.c) {
                return UG2.a;
            }
            try {
                Object obj3 = BG2.a;
                nu2 = BG2.g(context).getString("conversation_language", null);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            if (AbstractC2894ag3.b((String) nu2, str)) {
                return UG2.a;
            }
            try {
                Object obj4 = BG2.a;
                BG2.g(context).edit().putString("conversation_language", str).apply();
            } catch (Throwable unused) {
            }
            C2544Yl2 c2544Yl2 = BG2.d;
            Object obj5 = BG2.a;
            EnumC8942xG2 enumC8942xG2H = BG2.h(BG2.a(context), str);
            c2544Yl2.getClass();
            c2544Yl2.j(null, enumC8942xG2H);
            return UG2.a;
        }
    }
}
