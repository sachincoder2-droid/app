package defpackage;

import android.content.Context;
import java.util.Set;

/* JADX INFO: renamed from: Yx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2592Yx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2592Yx2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2592Yx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2592Yx2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C3770dy2 c3770dy2 = C3770dy2.a;
        Context context = this.S;
        c3770dy2.g(context);
        C2544Yl2 c2544Yl2 = C3770dy2.c;
        AbstractC2176Ux2 abstractC2176Ux2 = (AbstractC2176Ux2) c2544Yl2.getValue();
        boolean z = abstractC2176Ux2 instanceof C1968Sx2;
        UG2 ug2 = UG2.a;
        if (!z && !(abstractC2176Ux2 instanceof C2072Tx2)) {
            return ug2;
        }
        try {
            context.getPackageManager().getPackageInfo("com.termux", 0);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        Set set = AbstractC2280Vx2.a;
        AbstractC2176Ux2 c2072Tx2 = (AbstractC2176Ux2) c2544Yl2.getValue();
        C1864Rx2 c1864Rx2 = C1864Rx2.c;
        if (zBooleanValue && ((c2072Tx2 instanceof C1968Sx2) || (c2072Tx2 instanceof C2072Tx2))) {
            c2072Tx2 = c1864Rx2;
        } else if (c2072Tx2 instanceof C1968Sx2) {
            c2072Tx2 = new C2072Tx2(((C1968Sx2) c2072Tx2).a);
        }
        if (!c2072Tx2.equals(c2544Yl2.getValue())) {
            c2544Yl2.getClass();
            c2544Yl2.j(null, c2072Tx2);
            if (c2072Tx2.equals(c1864Rx2)) {
                AbstractC3806e6.c("TERMUX get installed (seen by the package manager)");
                C3770dy2.b(context);
            }
        }
        return ug2;
    }
}
