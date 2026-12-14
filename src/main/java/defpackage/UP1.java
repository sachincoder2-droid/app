package defpackage;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ PackageManager T;
    public final /* synthetic */ Intent U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UP1(PackageManager packageManager, Intent intent, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = packageManager;
        this.U = intent;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        UP1 up1 = new UP1(this.T, this.U, interfaceC4174fU);
        up1.S = obj;
        return up1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [NU1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.Collection] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        Gg3.i(obj);
        PackageManager packageManager = this.T;
        try {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(this.U, 0);
            nu1 = new ArrayList(AbstractC7088qM.r(listQueryIntentActivities, 10));
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                String str = resolveInfo.activityInfo.name;
                CharSequence charSequenceLoadLabel = resolveInfo.loadLabel(packageManager);
                String string = charSequenceLoadLabel != null ? charSequenceLoadLabel.toString() : null;
                if (string == null) {
                    string = "";
                }
                nu1.add(new C8709wP1(str, string));
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Q50.O : nu1;
    }
}
