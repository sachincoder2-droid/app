package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3775e {
    public static final C3775e a = new C3775e();
    public static final List b = AbstractC6820pM.i(new C5911ly1("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"), new C5911ly1("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity"), new C5911ly1("com.oplus.battery", "com.oplus.powermanager.fuelgaue.PowerUsageModelActivity"), new C5911ly1("com.oppo.safe", "com.oppo.safe.permission.startup.StartupAppListActivity"), new C5911ly1("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"), new C5911ly1("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"), new C5911ly1("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity"), new C5911ly1("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"), new C5911ly1("com.letv.android.letvsafe", "com.letv.android.letvsafe.AutobootManageActivity"), new C5911ly1("com.asus.mobilemanager", "com.asus.mobilemanager.autostart.AutoStartActivity"), new C5911ly1("com.samsung.android.lool", "com.samsung.android.sm.battery.ui.BatteryActivity"), new C5911ly1("com.transsion.phonemaster", "com.cyin.himgr.autostart.AutoStartActivity"), new C5911ly1("com.transsion.phonemaster", "com.cyin.himgr.applicationmanager.view.activity.ApplicationManagerActivity"));

    public static ComponentName c(Context context) {
        return new ComponentName(context.getApplicationContext(), (Class<?>) MayaAccessibilityService.class);
    }

    public static boolean d(Context context) {
        List<C5911ly1> list = b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C5911ly1 c5911ly1 : list) {
            if (new Intent().setComponent(new ComponentName((String) c5911ly1.O, (String) c5911ly1.P)).resolveActivity(context.getPackageManager()) != null) {
                return true;
            }
        }
        return false;
    }

    public static String e(Context context) {
        int iOrdinal = l(context).ordinal();
        if (iOrdinal == 0) {
            return "Accessibility service chalu hai.";
        }
        if (iOrdinal == 1) {
            return "Accessibility service abhi wapas connect ho rahi hai — do second ruk ke phir bolo.";
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return "Accessibility service OFF hai — Maya app ke menu me 'Accessibility' page se ya Settings > Accessibility me 'Maya' ON kar do, phir bolo. (Paytm jaise app ke liye band ki thi to kaam hone ke baad wapas ON karna.)";
            }
            throw new C6288nN();
        }
        if (context == null) {
            Context context2 = MayaApplication.O;
            context = MayaApplication.O;
        }
        if (context != null) {
            C6536oI.c0(context);
        }
        int iOrdinal2 = (context != null ? C6536oI.A(context) : EnumC4043f.T).ordinal();
        if (iOrdinal2 == 0) {
            return "Accessibility ON hi hai, par notification panel ke 'Active apps' me Maya ko Stop dabaya gaya tha — usse Android Maya ki accessibility bhi band kar deta hai. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega. Aage se mujhe band karna ho to mic button ya notification ka 'Band karo' use karna, Stop nahi.";
        }
        if (iOrdinal2 == 1) {
            return "Accessibility ON hi hai, par Maya ko Force stop ya Recent apps se band kiya gaya tha, isliye Android ne uski service rok di. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega.";
        }
        if (iOrdinal2 == 2) {
            return "Accessibility ON hi hai, par Maya ka app beech me band pad gaya tha, isliye service ruk gayi. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega.";
        }
        if (iOrdinal2 == 3) {
            return "Accessibility ON hi hai, par phone ne background me Maya ko band kar diya (battery saver / cleaner). Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega. Baar baar ho raha hai to Maya ko battery optimisation se hata do aur Autostart ON kar do.";
        }
        if (iOrdinal2 == 4 || iOrdinal2 == 5) {
            return "Accessibility ON hi hai, par Android abhi Maya ki service nahi chala raha. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega.";
        }
        throw new C6288nN();
    }

    public static String f() {
        Context context = MayaApplication.O;
        return e(MayaApplication.O);
    }

    public static boolean g(Context context) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        try {
            Object systemService = context.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            ComponentName componentNameC = c(context);
            if (accessibilityManager != null && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) != null && !enabledAccessibilityServiceList.isEmpty()) {
                for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                    if (AbstractC8011tn2.n(accessibilityServiceInfo.getId(), componentNameC.flattenToShortString()) || AbstractC8011tn2.n(accessibilityServiceInfo.getId(), componentNameC.flattenToString())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean h(Context context) {
        boolean z = true;
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            if (string == null) {
                string = "";
            }
            ComponentName componentNameC = c(context);
            List listD0 = AbstractC5868ln2.d0(string, new char[]{':'}, 0, 6);
            if (listD0.isEmpty()) {
                z = false;
            } else {
                Iterator it = listD0.iterator();
                while (it.hasNext()) {
                    String string2 = AbstractC5868ln2.s0((String) it.next()).toString();
                    if (AbstractC8011tn2.n(string2, componentNameC.flattenToString()) || AbstractC8011tn2.n(string2, componentNameC.flattenToShortString())) {
                    }
                }
                z = false;
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean i(Context context) {
        Iterator it = b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Object nu1 = UG2.a;
            if (!zHasNext) {
                try {
                    context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                return !(nu1 instanceof NU1);
            }
            C5911ly1 c5911ly1 = (C5911ly1) it.next();
            Intent intentAddFlags = new Intent().setComponent(new ComponentName((String) c5911ly1.O, (String) c5911ly1.P)).addFlags(268435456);
            if (intentAddFlags.resolveActivity(context.getPackageManager()) != null) {
                try {
                    context.startActivity(intentAddFlags);
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                if (!(nu1 instanceof NU1)) {
                    return true;
                }
            }
        }
    }

    public static void j(Context context) {
        C7191qj1.z("accessibility settings");
        Intent intentAddFlags = new Intent("android.settings.ACCESSIBILITY_SETTINGS").addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 30) {
            Intent intentAddFlags2 = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS").putExtra("android.intent.extra.COMPONENT_NAME", c(context).flattenToString()).addFlags(268435456);
            if (intentAddFlags2.resolveActivity(context.getPackageManager()) != null) {
                try {
                    context.startActivity(intentAddFlags2);
                    return;
                } catch (Throwable unused) {
                }
            }
        }
        try {
            context.startActivity(intentAddFlags);
        } catch (Throwable unused2) {
        }
    }

    public static String k(EnumC6721p enumC6721p) {
        int iOrdinal = enumC6721p.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return "error";
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return "needs_permission";
        }
        throw new C6288nN();
    }

    public static EnumC6721p l(Context context) {
        EnumC6721p enumC6721p = EnumC6721p.R;
        if (context == null || !h(context)) {
            return enumC6721p;
        }
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        if (MayaAccessibilityService.V != null) {
            return EnumC6721p.O;
        }
        return g(context) ? EnumC6721p.P : EnumC6721p.Q;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0093 -> B:35:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(long r18, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3775e.a(long, fU):java.lang.Object");
    }
}
