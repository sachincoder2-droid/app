package defpackage;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: renamed from: Px1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1655Px1 {
    static {
        Ki3.U("PackageManagerHelper");
    }

    public static void a(Context context, Class cls, boolean z) {
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z2 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z2 = true;
            }
            if (z == z2) {
                Ki3.w().getClass();
            } else {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
                Ki3.w().getClass();
            }
        } catch (Exception unused) {
            Ki3.w().getClass();
        }
    }
}
