package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Y11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y11(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Set set = AbstractC3941ec0.a;
        String string = this.S.getApplicationContext().getSharedPreferences("maya_faith_note", 0).getString("faith_v1", null);
        if (string == null || AbstractC8011tn2.o(string)) {
            return null;
        }
        return string;
    }
}
