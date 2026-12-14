package defpackage;

import android.content.pm.PackageManager;
import java.util.List;

/* JADX INFO: renamed from: so1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7746so1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8014to1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7746so1(C8014to1 c8014to1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8014to1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7746so1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7746so1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        C5068io1 c5068io1B;
        Gg3.i(obj);
        C8014to1 c8014to1 = this.S;
        String str = this.T;
        if (str != null) {
            List list = C8014to1.b;
            c8014to1.getClass();
            if (!AbstractC8011tn2.o(str) && (c5068io1B = c8014to1.b(str, true)) != null) {
                return c5068io1B;
            }
        }
        PackageManager packageManager = c8014to1.a.getPackageManager();
        for (String str2 : C8014to1.b) {
            if (packageManager.getLaunchIntentForPackage(str2) != null) {
                try {
                    nu1 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str2, 0)).toString();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str3 = (String) nu1;
                if (str3 == null) {
                    str3 = "Notes";
                }
                return new C5068io1(str2, str3);
            }
        }
        C5068io1 c5068io1B2 = c8014to1.b("notes", false);
        if (c5068io1B2 != null) {
            return c5068io1B2;
        }
        C5068io1 c5068io1B3 = c8014to1.b("notepad", false);
        if (c5068io1B3 != null) {
            return c5068io1B3;
        }
        C5068io1 c5068io1B4 = c8014to1.b("memo", false);
        return c5068io1B4 == null ? c8014to1.b("keep", false) : c5068io1B4;
    }
}
