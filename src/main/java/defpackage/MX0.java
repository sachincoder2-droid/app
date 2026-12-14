package defpackage;

import android.content.Context;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class MX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MX0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MX0(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.S;
        String str = this.T;
        try {
            nu1 = Integer.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getInt("match_size_".concat(str), 2));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = 2;
        }
        if (!((str.equals("ludo") || str.equals("snakes")) ? AbstractC6820pM.i(2, 4) : Collections.singletonList(2)).contains(Integer.valueOf(((Number) nu1).intValue()))) {
            nu1 = null;
        }
        Integer num = (Integer) nu1;
        return new Integer(num != null ? num.intValue() : 2);
    }
}
