package defpackage;

import android.content.ComponentName;
import android.content.Context;
import com.getmaya.android.relay.SendToPcActivity;

/* JADX INFO: loaded from: classes.dex */
public final class SQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SQ1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        SQ1 sq1 = (SQ1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        sq1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new SQ1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            Context applicationContext = this.S.a.getApplicationContext();
            int i = C5124j2.f.l(applicationContext).i() ? 1 : 2;
            ComponentName componentName = new ComponentName(applicationContext, (Class<?>) SendToPcActivity.class);
            if (applicationContext.getPackageManager().getComponentEnabledSetting(componentName) != i) {
                applicationContext.getPackageManager().setComponentEnabledSetting(componentName, i, 1);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
