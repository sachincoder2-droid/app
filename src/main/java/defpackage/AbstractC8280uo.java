package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8280uo {
    public static final List a = AbstractC6820pM.i("com.miui.permcenter.permissions.PermissionsEditorActivity", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");

    public static String a(EnumC8012to enumC8012to) {
        int iOrdinal = enumC8012to.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return "";
        }
        if (iOrdinal == 2) {
            return " Wajah lagbhag pakki hai: is Xiaomi/Redmi/POCO phone me is app ke liye 'Display pop-up windows while running in the background' permission band hai, isliye background se doosra app screen pe nahi aa pata. User ko batao: Settings > Apps > Manage apps > ye app > Other permissions me wo permission Allow kar de (ya is app ki Settings > Advanced > Permissions me 'Open apps from the background' wala button dabaye). Uske baad dobara bolne ko kaho.";
        }
        if (iOrdinal == 3) {
            return " Ye Xiaomi/Redmi/POCO phone hai: aksar wajah ye hoti hai ki is app ke liye 'Display pop-up windows while running in the background' permission band hota hai. User se kaho ki Settings > Apps > Manage apps > ye app > Other permissions me ise dekh le aur Allow kar de.";
        }
        throw new C6288nN();
    }

    public static boolean b(Context context) {
        String packageName = context.getPackageName();
        Iterator it = a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Object nu1 = UG2.a;
            if (!zHasNext) {
                Intent intentPutExtra = new Intent("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", packageName);
                if (intentPutExtra.resolveActivity(context.getPackageManager()) != null) {
                    C7191qj1.z("system screen");
                    try {
                        context.startActivity(intentPutExtra.addFlags(268435456));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (!(nu1 instanceof NU1)) {
                        return true;
                    }
                }
                return AbstractC6761p73.a(context);
            }
            Intent intentPutExtra2 = new Intent("miui.intent.action.APP_PERM_EDITOR").setClassName("com.miui.securitycenter", (String) it.next()).putExtra("extra_pkgname", packageName);
            if (intentPutExtra2.resolveActivity(context.getPackageManager()) != null) {
                C7191qj1.z("system screen");
                try {
                    context.startActivity(intentPutExtra2.addFlags(268435456));
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                if (!(nu1 instanceof NU1)) {
                    return true;
                }
            }
        }
    }

    public static EnumC8012to c(Context context) {
        Object nu1;
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (!AbstractC5868ln2.x(lowerCase, "xiaomi", false) && !AbstractC5868ln2.x(lowerCase, "redmi", false) && !AbstractC5868ln2.x(lowerCase, "poco", false)) {
            return EnumC8012to.O;
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            Class cls = Integer.TYPE;
            Object objInvoke = AppOpsManager.class.getMethod("checkOpNoThrow", cls, cls, String.class).invoke(appOpsManager, 10021, Integer.valueOf(Process.myUid()), context.getPackageName());
            nu1 = objInvoke instanceof Integer ? (Integer) objInvoke : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Integer num = (Integer) (nu1 instanceof NU1 ? null : nu1);
        if (num != null && num.intValue() == 0) {
            return EnumC8012to.P;
        }
        return (num != null && num.intValue() == 1) ? EnumC8012to.Q : EnumC8012to.R;
    }
}
