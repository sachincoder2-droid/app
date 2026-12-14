package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.getmaya.android.push.MayaMessagingService;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class H91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C5766lQ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H91(Context context, boolean z, C5766lQ1 c5766lQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = z;
        this.U = c5766lQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        H91 h91 = (H91) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        h91.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new H91(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        I91 i91 = I91.a;
        Context context = this.S;
        PackageManager packageManager = context.getPackageManager();
        boolean z = this.T;
        int i = z ? 0 : 2;
        Iterator it = AbstractC6820pM.i("com.google.firebase.iid.FirebaseInstanceIdReceiver", MayaMessagingService.class.getName()).iterator();
        while (it.hasNext()) {
            try {
                ComponentName componentName = new ComponentName(context, (String) it.next());
                if (packageManager.getComponentEnabledSetting(componentName) != i) {
                    packageManager.setComponentEnabledSetting(componentName, i, 1);
                }
            } catch (Throwable unused) {
            }
        }
        File file = AbstractC3806e6.a;
        String str = z ? "on" : (String) this.U.O;
        I91 i92 = I91.a;
        AbstractC7896tN0.l("PUSH ", str, " token present=", I91.e(context).length() > 0 ? "yes" : "no");
        return UG2.a;
    }
}
