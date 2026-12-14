package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.agentic.HunterSttNative;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.play.PlayActionReceiver;
import java.io.File;
import java.net.URLEncoder;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Gm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0675Gm0 implements OU, EN, InterfaceC5336jo2, InterfaceC1484Og2, InterfaceC0202By, InterfaceC7339rI, KM1 {
    public static C0675Gm0 P;
    public static volatile String V;
    public static volatile long W;
    public static volatile long X;
    public static volatile long f0;
    public final /* synthetic */ int O;
    public static final C0675Gm0 Q = new C0675Gm0(1);
    public static final C0675Gm0 R = new C0675Gm0(2);
    public static final /* synthetic */ C0675Gm0 S = new C0675Gm0(4);
    public static final C0675Gm0 T = new C0675Gm0(6);
    public static final /* synthetic */ C0675Gm0 U = new C0675Gm0(7);
    public static final C0675Gm0 Y = new C0675Gm0(9);
    public static final C0675Gm0 Z = new C0675Gm0(10);
    public static final C0675Gm0 a0 = new C0675Gm0(11);
    public static final C0675Gm0 b0 = new C0675Gm0(12);
    public static final C0675Gm0 c0 = new C0675Gm0(13);
    public static final C0675Gm0 d0 = new C0675Gm0(15);
    public static final C0675Gm0 e0 = new C0675Gm0(16);

    public /* synthetic */ C0675Gm0(int i) {
        this.O = i;
    }

    public static String A(String str) {
        return AbstractC6552oM.Q(AbstractC5868ln2.e0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '/'), new String[]{"/"}), "/", null, null, C3169bi0.a0, 30);
    }

    public static void B(Context context) {
        NotificationManager notificationManagerN = N(context);
        if (notificationManagerN == null) {
            return;
        }
        try {
            NotificationChannel notificationChannel = new NotificationChannel("maya_play", AbstractC8765wc3.h(context, R.string.system_play_channel, new Object[0]), 4);
            notificationChannel.setDescription(AbstractC8765wc3.h(context, R.string.system_play_channel_desc, new Object[0]));
            notificationManagerN.createNotificationChannel(notificationChannel);
        } catch (Throwable unused) {
        }
    }

    public static AccessibilityNodeInfo E(MayaAccessibilityService mayaAccessibilityService) {
        Object next;
        String strY;
        List listK0 = AbstractC6552oM.k0(mayaAccessibilityService.i(new C7161qd1(mayaAccessibilityService, mayaAccessibilityService.K().f(), mayaAccessibilityService.K().g(), 0)), new G30(mayaAccessibilityService, 4));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK0) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
            String strY2 = Y(0, accessibilityNodeInfo, new StringBuilder());
            if (!AbstractC5868ln2.x(strY2, "subscribe", false) && !AbstractC5868ln2.x(strY2, "view channel", false) && !AbstractC5868ln2.x(strY2, "go to channel", false) && !AbstractC5868ln2.x(strY2, "#shorts", false) && !AbstractC5868ln2.x(strY2, " shorts", false) && !AbstractC8011tn2.u(strY2, "shorts", false) && !AbstractC5868ln2.x(strY2, "short video", false)) {
                C4696hQ1 c4696hQ1 = new C4696hQ1();
                K(c4696hQ1, accessibilityNodeInfo, 0);
                if (!c4696hQ1.O) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            strY = Y(0, (AccessibilityNodeInfo) next, new StringBuilder());
            if (Pattern.compile("\\b\\d{1,2}:\\d{2}\\b").matcher(strY).find() || AbstractC5868ln2.x(strY, "minute", false) || AbstractC5868ln2.x(strY, "hour", false)) {
                break;
            }
        } while (!AbstractC5868ln2.x(strY, "ghanta", false));
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo2 == null) {
            accessibilityNodeInfo2 = (AccessibilityNodeInfo) AbstractC6552oM.K(arrayList);
        }
        if (accessibilityNodeInfo2 == null && (!listK0.isEmpty())) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.u("YT ", listK0.size(), " big cards but all channel/sponsored/short — not tapping");
        } else if (accessibilityNodeInfo2 != null && accessibilityNodeInfo2 != AbstractC6552oM.K(listK0)) {
            AbstractC3806e6.c("YT skipped the top card (channel/subscribe) and picked a real result");
        }
        return accessibilityNodeInfo2;
    }

    public static String F(Boolean bool) {
        if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
            return "y";
        }
        if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
            return "n";
        }
        if (bool == null) {
            return "?";
        }
        throw new C6288nN();
    }

    public static String G(String str, String str2) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '/');
        return (AbstractC5868ln2.y(strT0, '/') || AbstractC8011tn2.o(str2)) ? strT0 : NK.g(str2, "/", strT0);
    }

    public static String H(Context context, String str) {
        switch (str.hashCode()) {
            case -1367590532:
                return !str.equals("carrom") ? str : AbstractC8765wc3.h(context, R.string.toolsui_carrom_title, new Object[0]);
            case -898031821:
                return !str.equals("snakes") ? str : AbstractC8765wc3.h(context, R.string.toolsui_snakes_title, new Object[0]);
            case 3333076:
                return !str.equals("ludo") ? str : AbstractC8765wc3.h(context, R.string.toolsui_ludo_title, new Object[0]);
            case 94627584:
                return !str.equals("chess") ? str : AbstractC8765wc3.h(context, R.string.toolsui_games_chess, new Object[0]);
            default:
                return str;
        }
    }

    public static final void K(C4696hQ1 c4696hQ1, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        if (c4696hQ1.O || accessibilityNodeInfo == null || i > 6) {
            return;
        }
        for (CharSequence charSequence : AbstractC6820pM.i(accessibilityNodeInfo.getText(), accessibilityNodeInfo.getContentDescription())) {
            Set set = U2.a;
            if (U2.a(charSequence != null ? charSequence.toString() : null)) {
                c4696hQ1.O = true;
                return;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            K(c4696hQ1, accessibilityNodeInfo.getChild(i2), i + 1);
        }
    }

    public static EN0 L(int i, long j, List list) {
        if ((i & 4) != 0) {
            j = 9187343241974906880L;
        }
        return new EN0(list, null, 0L, j, 0);
    }

    public static X7 M(C0675Gm0 c0675Gm0, C4084f8 c4084f8, String str, int i, boolean z, int i2, boolean z2, long j, InterfaceC0139Bi0 interfaceC0139Bi0, int i3) {
        boolean z3 = (i3 & 8) != 0 ? false : z;
        int i4 = (i3 & 16) != 0 ? 2 : i2;
        boolean z4 = (i3 & 32) != 0 ? false : z2;
        long j2 = (i3 & 64) != 0 ? 0L : j;
        c0675Gm0.getClass();
        if (c4084f8.b()) {
            return new X7(C8933xE1.f(), "", str, z3, 0, false, C8933xE1.a, Collections.singletonMap("X-Maya-Purpose", AbstractC2951au1.c(i)), j2, interfaceC0139Bi0, 48);
        }
        return new X7(c4084f8.a.b, c4084f8.b, str, z3, i4, z4, null, null, j2, interfaceC0139Bi0, 192);
    }

    public static NotificationManager N(Context context) {
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            return (NotificationManager) systemService;
        }
        return null;
    }

    public static PendingIntent O(C0675Gm0 c0675Gm0, Context context, int i, String str) {
        c0675Gm0.getClass();
        return PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", str).addFlags(335544320), 201326592);
    }

    public static KN1 Q(List list, long j, float f, int i) {
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        return new KN1(list, null, j2, f, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C7026q70 R(int i, Context context, boolean z, boolean z2) {
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        Object nu5;
        Object nu6;
        String str;
        boolean z3 = true;
        boolean z4 = (i & 2) != 0 ? false : z;
        boolean z5 = (i & 4) != 0 ? false : z2;
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        DayOfWeek dayOfWeek = localDateTimeNow.getDayOfWeek();
        int hour = localDateTimeNow.getHour();
        int value = dayOfWeek.getValue();
        boolean z6 = dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
            nu1 = Boolean.valueOf(intExtra == 2 || intExtra == 5);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        Object obj2 = "none";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(1)) {
                    nu2 = "wifi";
                } else {
                    nu2 = (networkCapabilities.hasTransport(0) || networkCapabilities.hasCapability(12)) ? "mobile" : "none";
                }
                obj2 = (String) (nu2 instanceof NU1 ? "none" : nu2);
            }
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        String str2 = obj2;
        try {
            AudioDeviceInfo[] devices = ((AudioManager) context.getSystemService("audio")).getDevices(2);
            int length = devices.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z3 = false;
                    break;
                }
                AudioDeviceInfo audioDeviceInfo = devices[i2];
                if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 22) {
                    break;
                    break;
                    break;
                    break;
                    break;
                }
                i2++;
            }
            nu3 = Boolean.valueOf(z3);
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        Object obj3 = Boolean.FALSE;
        if (nu3 instanceof NU1) {
            nu3 = obj3;
        }
        boolean zBooleanValue2 = ((Boolean) nu3).booleanValue();
        try {
            nu4 = Boolean.valueOf(((PowerManager) context.getSystemService("power")).isInteractive());
        } catch (Throwable th4) {
            nu4 = new NU1(th4);
        }
        Object obj4 = Boolean.FALSE;
        if (nu4 instanceof NU1) {
            nu4 = obj4;
        }
        boolean zBooleanValue3 = ((Boolean) nu4).booleanValue();
        try {
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            nu5 = MayaAccessibilityService.W;
        } catch (Throwable th5) {
            nu5 = new NU1(th5);
        }
        String str3 = (String) (nu5 instanceof NU1 ? null : nu5);
        if (z5) {
            str = "call";
        } else if (z4) {
            str = "maya_speaking";
        } else {
            try {
                nu6 = Boolean.valueOf(((AudioManager) context.getSystemService("audio")).isMusicActive());
            } catch (Throwable th6) {
                nu6 = new NU1(th6);
            }
            Object obj5 = Boolean.FALSE;
            if (nu6 instanceof NU1) {
                nu6 = obj5;
            }
            str = ((Boolean) nu6).booleanValue() ? "media" : "solo";
        }
        return new C7026q70(hour, value, z6, zBooleanValue, str2, zBooleanValue2, zBooleanValue3, str3, str, null);
    }

    public static String S(int i, long j) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        String str = V;
        if (str == null) {
            return null;
        }
        if (j - W > 120000) {
            str = null;
        }
        return str;
    }

    public static String Y(int i, AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb) {
        if (accessibilityNodeInfo == null || i > 6) {
            return sb.toString().toLowerCase(Locale.ROOT);
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null) {
            sb.append(text);
            sb.append(' ');
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null) {
            sb.append(contentDescription);
            sb.append(' ');
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            Y(i + 1, accessibilityNodeInfo.getChild(i2), sb);
        }
        return sb.toString().toLowerCase(Locale.ROOT);
    }

    public static String a0(AbstractC1344Mx2 abstractC1344Mx2, boolean z) {
        if (abstractC1344Mx2.equals(C1137Kx2.e)) {
            return "";
        }
        if (abstractC1344Mx2.equals(C1137Kx2.d)) {
            return "Termux me command chalane ki permission ka popup aaya tha, par allow nahi hua. User ko bolo ki dobara kehne pe popup phir aayega aur 'Allow' dabana hai.";
        }
        if (abstractC1344Mx2.equals(C1137Kx2.b)) {
            return (z ? "Android ab is permission ka popup nahi dikha raha, isliye maine Maya ki app settings khol di hai. User ko bolo: " : "Android ab is permission ka popup nahi dikha raha, aur settings ka page bhi mujhse khula nahi. User ko bolo: phone ki Settings → Apps → Maya → ").concat("Permissions → Additional permissions → 'Run commands in Termux environment' → Allow, phir dobara bole.");
        }
        if (abstractC1344Mx2.equals(C1137Kx2.c)) {
            return "Termux ki permission ka popup main abhi dikha nahi payi. User ko bolo: Maya app kholo → Settings → Advanced → Permissions → 'Termux commands' → Allow.";
        }
        if (abstractC1344Mx2.equals(C1137Kx2.f)) {
            return "Termux is phone pe install nahi hai (ya main use dekh nahi pa rahi). Main khud la sakti hoon: termux_get_app chalao — wo owner ke Turmux-setup release se Termux.apk (~114 MB) download karke installer kholta hai, user ko sirf Install dabana hai. User ko pehle size bata do. Play Store wala version mat lena — wo chalega nahi.";
        }
        if (abstractC1344Mx2 instanceof C1240Lx2) {
            return (((C1240Lx2) abstractC1344Mx2).b ? "Is phone pe Termux ka Play Store wala version hai. " : "Is phone pe Termux ka aisa version hai jo bahut purana ya badla hua hai. ").concat("Is version me doosri app se command chalane ka raasta hi nahi hai, isliye permission ka popup aa hi nahi sakta — ye kisi permission ya setting se theek nahi hoga, aur 'Allow kar do' mat bolna. User ko saaf batao: is Termux ko uninstall karna padega (uske andar jo kuch hai wo chala jayega), phir F-Droid se Termux install karna hai. Maya app me Settings → Advanced → Permissions → 'Termux commands' pe iske button hain.");
        }
        throw new C6288nN();
    }

    public static String b0(String str, AbstractC1344Mx2 abstractC1344Mx2, long j, C1033Jx2 c1033Jx2, C0617Fx2 c0617Fx2) {
        String strG;
        String str2 = "";
        if (c1033Jx2.a) {
            String strW = w(c1033Jx2.b);
            if (strW.length() == 0) {
                strW = "?";
            }
            String strW2 = w(c1033Jx2.c);
            strG = NK.g(c1033Jx2.a() ? "play:" : "other:", strW, strW2.length() == 0 ? "" : "@".concat(strW2));
        } else {
            strG = "none";
        }
        String strF = F(c1033Jx2.d);
        String strF2 = F(c1033Jx2.e);
        if (c0617Fx2 != null) {
            str2 = " rb=" + (c0617Fx2.c ? 1 : 0) + " ra=" + (c0617Fx2.d ? 1 : 0) + " again=" + c0617Fx2.e;
        }
        StringBuilder sbB = AbstractC2868ab2.b("TERMUX permission ", str, " -> ");
        sbB.append(abstractC1344Mx2.a);
        sbB.append(" in ");
        sbB.append(j);
        AbstractC0707Gu0.p(sbB, "ms build=", strG, " defined=", strF);
        return AbstractC1329Mu.i(" service=", strF2, str2, sbB);
    }

    public static EN0 d0(List list, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        return new EN0(list, null, R73.a(0.0f, f), R73.a(0.0f, f2), 0);
    }

    public static EN0 e0(C5911ly1[] c5911ly1Arr, float f, int i) {
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        C5911ly1[] c5911ly1Arr2 = (C5911ly1[]) Arrays.copyOf(c5911ly1Arr, c5911ly1Arr.length);
        long jA = R73.a(0.0f, 0.0f);
        long jA2 = R73.a(0.0f, f);
        ArrayList arrayList = new ArrayList(c5911ly1Arr2.length);
        for (C5911ly1 c5911ly1 : c5911ly1Arr2) {
            arrayList.add(new C8427vM(((C8427vM) c5911ly1.P).a));
        }
        ArrayList arrayList2 = new ArrayList(c5911ly1Arr2.length);
        for (C5911ly1 c5911ly2 : c5911ly1Arr2) {
            arrayList2.add(Float.valueOf(((Number) c5911ly2.O).floatValue()));
        }
        return new EN0(arrayList, arrayList2, jA, jA2, 0);
    }

    public static boolean f0(Context context) {
        C5412k6 c5412k6C = AbstractC8646w93.c(context);
        if (!c5412k6C.a) {
            return false;
        }
        Set set = CC2.a;
        if (CC2.a((GB2) WM0.w.v(context).p.O.getValue(), EnumC3872eL1.R)) {
            return AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(c5412k6C.b).toString(), '/'), "maya-plan://agentic") || S72.g.d(context).r();
        }
        return false;
    }

    public static EnumC4878i6 g0(AH2 ah2) {
        boolean zEquals = ah2.equals(C8678wH2.a);
        EnumC4878i6 enumC4878i6 = EnumC4878i6.U;
        if (zEquals) {
            return enumC4878i6;
        }
        if (ah2 instanceof C9482zH2) {
            return EnumC4878i6.X;
        }
        if (!(ah2 instanceof C8946xH2)) {
            if (ah2 instanceof C9214yH2) {
                return enumC4878i6;
            }
            throw new C6288nN();
        }
        int iC = AbstractC0094Ax.C(((C8946xH2) ah2).a);
        if (iC == 0) {
            return EnumC4878i6.V;
        }
        if (iC == 1) {
            return EnumC4878i6.W;
        }
        if (iC == 2) {
            return EnumC4878i6.Y;
        }
        if (iC == 3) {
            return EnumC4878i6.Z;
        }
        if (iC == 4) {
            return EnumC4878i6.b0;
        }
        if (iC == 5) {
            return EnumC4878i6.a0;
        }
        throw new C6288nN();
    }

    public static final AbstractBinderC6771p93 h0(PackageInfo packageInfo, AbstractBinderC6771p93... abstractBinderC6771p93Arr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        Ga3 ga3 = new Ga3(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < abstractBinderC6771p93Arr.length; i++) {
            if (abstractBinderC6771p93Arr[i].equals(ga3)) {
                return abstractBinderC6771p93Arr[i];
            }
        }
        return null;
    }

    public static final C4273fq1 i() {
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        return (C4273fq1) C8537vl0.c.getValue();
    }

    public static void i0(Object obj) {
        ((P33) obj).zzb.d();
    }

    public static void j0(RF0 rf0, Map.Entry entry) {
        R33 r33 = (R33) entry.getKey();
        EnumC5689l73 enumC5689l73 = EnumC5689l73.P;
        r33.getClass();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    public static final boolean k0(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z;
        AbstractBinderC6771p93 abstractBinderC6771p93H0;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z) {
                    abstractBinderC6771p93H0 = h0(packageInfo2, Lc3.a);
                } else {
                    abstractBinderC6771p93H0 = h0(packageInfo2, Lc3.a[0]);
                }
                if (abstractBinderC6771p93H0 != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z = true;
        if (packageInfo != null) {
            if (z) {
                abstractBinderC6771p93H0 = h0(packageInfo2, Lc3.a);
            } else {
                abstractBinderC6771p93H0 = h0(packageInfo2, Lc3.a[0]);
            }
            if (abstractBinderC6771p93H0 != null) {
                return true;
            }
        }
        return false;
    }

    public static final float l(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i = -(iBinarySearch + 1);
            int i2 = i - 1;
            if (i2 >= fArr.length - 1) {
                float f6 = fArr[fArr.length - 1];
                float f7 = fArr2[fArr.length - 1];
                if (f6 == 0.0f) {
                    return 0.0f;
                }
                return (f7 / f6) * f;
            }
            if (i2 == -1) {
                float f8 = fArr[0];
                f4 = fArr2[0];
                f5 = f8;
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                float f9 = fArr[i2];
                float f10 = fArr[i];
                f2 = fArr2[i2];
                f3 = f9;
                f4 = fArr2[i];
                f5 = f10;
            }
            fMax = fSignum * (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2);
        }
        return fMax;
    }

    public static boolean q(MayaAccessibilityService mayaAccessibilityService) {
        ArrayList arrayListI = mayaAccessibilityService.i(C9557za1.k0);
        if (arrayListI.isEmpty()) {
            return false;
        }
        Iterator it = arrayListI.iterator();
        while (it.hasNext()) {
            if (((AccessibilityNodeInfo) it.next()).isVisibleToUser()) {
                return true;
            }
        }
        return false;
    }

    public static C0513Ex2 r(AbstractC1344Mx2 abstractC1344Mx2) {
        if (abstractC1344Mx2.equals(C1137Kx2.e)) {
            return new C0513Ex2("Allowed. Termux also has one switch of its own, set once inside Termux. Tap Test to see whether a command reaches it.", 7, "Test");
        }
        if (abstractC1344Mx2.equals(C1137Kx2.d)) {
            return new C0513Ex2("Not allowed yet. Tap the button and choose Allow when Android asks.", 2, "Ask again");
        }
        if (abstractC1344Mx2.equals(C1137Kx2.b)) {
            return new C0513Ex2("Android is not showing the question on this phone, so it has to be allowed from Maya's page in Settings: Permissions, then Additional permissions, then \"Run commands in Termux environment\", then Allow.", 3, "Open settings");
        }
        if (abstractC1344Mx2.equals(C1137Kx2.c)) {
            return new C0513Ex2("The question could not be put on screen. Tap the button to ask now.", 2, "Ask again");
        }
        if (abstractC1344Mx2.equals(C1137Kx2.f)) {
            return new C0513Ex2("Termux is not on this phone. Tap Download Termux: Maya gets it (about 114 MB, the version she works with) and Android's installer opens; you only tap Install. The Play Store version will not do: other apps cannot run commands in it.", 5, "Download Termux");
        }
        if (abstractC1344Mx2 instanceof C1240Lx2) {
            return new C0513Ex2((((C1240Lx2) abstractC1344Mx2).b ? "This phone has the Play Store version of Termux. That version " : "This version of Termux is too old, or a changed build. It ").concat("has no way for another app to run commands, so there is no permission to give and no question to show. Uninstall it (what is inside it will be deleted), then install Termux from F-Droid."), 6, "Remove this Termux");
        }
        throw new C6288nN();
    }

    public static AbstractC0762Hi s(XS xs, EnumC8723wT enumC8723wT, long j, long j2) {
        C8187uT c8187uT;
        long j3 = xs.o;
        EnumC8723wT enumC8723wT2 = xs.n;
        if (enumC8723wT == enumC8723wT2 && j2 == j3) {
            return new C8455vT(1);
        }
        int iOrdinal = enumC8723wT.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            c8187uT = new C8187uT(XS.a(xs, 0L, null, null, null, null, null, null, null, null, enumC8723wT, 0L, 0L, j, 0L, 0L, null, 843775));
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new C6288nN();
                }
                if (!xs.c()) {
                    return new C8455vT(2);
                }
                c8187uT = new C8187uT(XS.a(xs, 0L, null, null, null, null, null, null, null, null, enumC8723wT, 0L, 0L, j, j, 0L, null, 843775));
            } else {
                if (enumC8723wT2 != EnumC8723wT.T && enumC8723wT2 != EnumC8723wT.U) {
                    return new C8455vT(3);
                }
                if (j2 <= 0) {
                    return new C8455vT(4);
                }
                if (j2 <= j) {
                    return new C8455vT(5);
                }
                c8187uT = new C8187uT(XS.a(xs, 0L, null, null, null, null, null, null, null, null, enumC8723wT, j2, 0L, j, 0L, j2 == j3 ? xs.s : 0L, null, 696319));
            }
        } else {
            if (!xs.c()) {
                return new C8455vT(2);
            }
            c8187uT = new C8187uT(XS.a(xs, 0L, null, null, null, null, null, null, null, null, enumC8723wT, 0L, 0L, j, 0L, 0L, null, 843775));
        }
        return c8187uT;
    }

    public static AbstractC1344Mx2 t(C1033Jx2 c1033Jx2) {
        if (!c1033Jx2.a) {
            return C1137Kx2.f;
        }
        if (c1033Jx2.f) {
            return C1137Kx2.e;
        }
        if (AbstractC2894ag3.b(c1033Jx2.d, Boolean.FALSE)) {
            return new C1240Lx2(c1033Jx2.a(), c1033Jx2.b);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:150:0x0296  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[PHI: r4
  0x0091: PHI (r4v24 java.lang.String) = (r4v1 java.lang.String), (r4v1 java.lang.String), (r4v1 java.lang.String), (r4v0 java.lang.String) binds: [B:40:0x0097, B:42:0x009a, B:44:0x00a0, B:36:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0189  */
    public static AbstractC5144j6 u(int i, Context context, boolean z) {
        String str;
        Object nu1;
        boolean z2;
        String str2;
        AbstractC4495gf3 abstractC4495gf3;
        Object obj;
        boolean z3;
        String str3;
        String str4;
        C7325rE1 c7325rE1;
        String str5;
        C4610h6 c4610h6;
        boolean z4 = (i & 2) != 0 ? true : z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        S72 s72D = S72.g.d(context);
        C5412k6 c5412k6C = AbstractC8646w93.c(context);
        AH2 ah2 = (AH2) C7833t8.c.getValue();
        C8933xE1 c8933xE1 = C8933xE1.a;
        if (C8933xE1.d == null) {
            C8933xE1.d = context.getApplicationContext();
        }
        if (AbstractC8011tn2.o(c5412k6C.c)) {
            C2221Vj c2221VjB = AbstractC8646w93.b(context);
            String str6 = c2221VjB != null ? c2221VjB.a : null;
            if (str6 == null) {
                str = "";
            } else {
                str = str6;
            }
        } else {
            str = "";
        }
        AbstractC4495gf3 abstractC4495gf3W = H53.w(context, ah2);
        String strD = s72D.D("hunter_tts_api_key");
        String str7 = strD == null ? "" : strD;
        Object obj2 = BG2.a;
        try {
            nu1 = BG2.g(context).getString("conversation_language", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str8 = (String) nu1;
        C3809e62 c3809e62 = S72.g;
        if (str8 == null) {
            str8 = "hinglish";
        }
        c3809e62.getClass();
        QH0 qh0G = C3809e62.g(str8);
        String str9 = qh0G.c;
        String str10 = qh0G.g;
        if (str10 == null || AbstractC8011tn2.o(str10)) {
            str10 = "hi-IN";
            if (qh0G.e || str9 == null || AbstractC8011tn2.o(str9)) {
                str9 = str10;
            }
        } else {
            str9 = str10;
        }
        if (AbstractC1123Ku0.g(str9.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str9, "en-IN"))) {
            if (!C7191qj1.U) {
                boolean z5 = HunterSttNative.INSTANCE.getAvailable() && C0083Au0.o.g(context);
                if (z5) {
                    C7191qj1.U = true;
                }
                if (!z5) {
                    z2 = false;
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        Set set = CC2.a;
        C7324rE0 c7324rE0 = WM0.w;
        boolean zA = CC2.a((GB2) c7324rE0.v(context).p.O.getValue(), EnumC3872eL1.R);
        boolean z6 = jCurrentTimeMillis < K7.d.b;
        C4545gr1 c4545gr1 = C4545gr1.a;
        String str11 = c5412k6C.h;
        boolean zA2 = CC2.a((GB2) c7324rE0.v(context).p.O.getValue(), EnumC3872eL1.S);
        String strD2 = s72D.D("hunter_tts_api_key");
        if (strD2 == null) {
            strD2 = "";
        }
        boolean z7 = !AbstractC8011tn2.o(strD2);
        EnumC7505rv0 enumC7505rv0F = C4545gr1.f(jCurrentTimeMillis, context, c5412k6C.b);
        if ((str11.equals("hunter_local") || str11.equals("hunter")) && C4545gr1.b) {
            str2 = "";
            abstractC4495gf3 = abstractC4495gf3W;
            C7238qv0 c7238qv0D = C4545gr1.d(context, str11, zA2, z7, false, enumC7505rv0F, 48);
            if (c7238qv0D.c instanceof C3745ds1) {
                String str12 = c7238qv0D.a;
                if (str12.equals("hunter_local")) {
                    obj = "hunter";
                } else {
                    obj = "hunter";
                    if (!str12.equals(obj)) {
                        z3 = false;
                    }
                    if (!z3) {
                        str4 = str2;
                    } else if (We3.i(c7238qv0D).a == EnumC8041tv0.O || !(We3.g(c7238qv0D) || c7238qv0D.i)) {
                        if (str12.equals(obj)) {
                            boolean z8 = c7238qv0D.h;
                        }
                        str4 = str2;
                    } else {
                        C0908Is1 c0908Is1E = C4545gr1.e(context);
                        if (c0908Is1E == null || (c7325rE1 = c0908Is1E.a) == null || (str3 = c7325rE1.a) == null) {
                            C2363Ws1 c2363Ws1 = C2363Ws1.a;
                            str3 = C2363Ws1.g().a;
                        }
                        str4 = str3;
                    }
                }
                z3 = true;
                if (!z3) {
                    str4 = str2;
                } else {
                    if (We3.i(c7238qv0D).a == EnumC8041tv0.O) {
                    }
                    if (str12.equals(obj)) {
                        boolean z9 = c7238qv0D.h;
                    }
                    str4 = str2;
                }
            } else {
                str4 = str2;
            }
        } else {
            abstractC4495gf3 = abstractC4495gf3W;
            str4 = "";
            str2 = str4;
        }
        C8933xE1 c8933xE2 = C8933xE1.a;
        Bb3 bb3H = C8933xE1.h();
        boolean z10 = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false);
        if (!c5412k6C.a) {
            return C4342g6.a;
        }
        if (!zA) {
            return new C4074f6(EnumC4878i6.Q);
        }
        if ((ah2 instanceof C8946xH2) && AbstractC7055qD2.f(((C8946xH2) ah2).a)) {
            return new C4074f6(g0(ah2));
        }
        String str13 = c5412k6C.b;
        boolean zB = AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str13).toString(), '/'), "maya-plan://agentic");
        if (!zB && (abstractC4495gf3 instanceof C7760ss)) {
            return new C4074f6(EnumC4878i6.O);
        }
        boolean zO = AbstractC8011tn2.o(str13);
        EnumC4878i6 enumC4878i6 = EnumC4878i6.P;
        if (zO) {
            return new C4074f6(enumC4878i6);
        }
        String str14 = c5412k6C.c;
        if (!zB && AbstractC8011tn2.o(str14) && !AbstractC2110Uh0.c(str13)) {
            return new C4074f6(enumC4878i6);
        }
        if (!(ah2 instanceof C9214yH2)) {
            return new C4074f6(g0(ah2));
        }
        EnumC4878i6 enumC4878i7 = EnumC4878i6.U;
        if (zB) {
            str5 = str2;
        } else {
            if (!(abstractC4495gf3 instanceof C8028ts)) {
                return abstractC4495gf3 instanceof C7492rs ? new C4074f6(EnumC4878i6.c0) : new C4074f6(enumC4878i7);
            }
            str5 = ((C8028ts) abstractC4495gf3).a;
        }
        if (!z4) {
            return new C4074f6(EnumC4878i6.S);
        }
        if (!z2) {
            return new C4074f6(EnumC4878i6.T);
        }
        if (zB) {
            if (bb3H.equals(AE1.c)) {
                enumC4878i7 = null;
            } else {
                if (bb3H instanceof DE1 ? true : bb3H instanceof EE1) {
                    if (bb3H.l(jCurrentTimeMillis)) {
                        enumC4878i7 = EnumC4878i6.d0;
                    } else {
                        enumC4878i7 = null;
                    }
                } else if (bb3H.equals(AE1.e)) {
                    enumC4878i7 = EnumC4878i6.e0;
                } else if (bb3H instanceof CE1) {
                    enumC4878i7 = EnumC4878i6.f0;
                } else if (bb3H.equals(AE1.h)) {
                    enumC4878i7 = EnumC4878i6.g0;
                } else if (bb3H instanceof FE1) {
                    enumC4878i7 = EnumC4878i6.V;
                } else if (bb3H instanceof HE1) {
                    enumC4878i7 = EnumC4878i6.W;
                } else if (bb3H.equals(AE1.g)) {
                    enumC4878i7 = EnumC4878i6.Y;
                } else if (bb3H.equals(AE1.d)) {
                    enumC4878i7 = EnumC4878i6.Z;
                } else if (bb3H instanceof GE1) {
                    enumC4878i7 = EnumC4878i6.a0;
                } else {
                    if (bb3H instanceof BE1 ? true : bb3H instanceof IE1) {
                        enumC4878i7 = EnumC4878i6.X;
                    } else if (!bb3H.equals(AE1.f)) {
                        throw new C6288nN();
                    }
                }
            }
            if (enumC4878i7 != null) {
                return new C4074f6(enumC4878i7);
            }
        }
        if (z6) {
            return new C4074f6(EnumC4878i6.R);
        }
        C3816e8 c3816e8 = ((C9214yH2) ah2).a.a;
        if (zB) {
            c4610h6 = new C4610h6(new C4084f8(C5412k6.a(c5412k6C, "deepseek-flash", str2, 16315), str5, c3816e8, str7, false, str4, z10, 160));
        } else {
            if (AbstractC8011tn2.o(str14)) {
                if (AbstractC8011tn2.o(str)) {
                    str = "openrouter/free";
                }
                return new C4610h6(new C4084f8(C5412k6.a(c5412k6C, str, null, 16379), str5, c3816e8, str7, true, str4, z10, 128));
            }
            c4610h6 = new C4610h6(new C4084f8(c5412k6C, str5, c3816e8, str7, false, str4, z10, 160));
        }
        return c4610h6;
    }

    public static Object v(int i, int i2, long j, InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        boolean z2 = (i2 & 2) != 0 ? true : z;
        if ((i2 & 4) != 0) {
            i = 3;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            int i4 = i3 < 1 ? 1 : i3;
            int i5 = 2;
            long j2 = 0;
            if (2 <= i4) {
                while (true) {
                    j2 += AbstractC8368v73.a[AbstractC9316yf3.i(i5 - 2, 0, 1)];
                    if (i5 == i4) {
                        break;
                    }
                    i5++;
                }
            }
            j = 3000 + (((long) i4) * 15000) + j2;
        }
        return AbstractC5030if3.h(AbstractC5651l00.b, new Z7(i3, j, null, context, z2), interfaceC4174fU);
    }

    public static String w(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '.' || cCharAt == '_' || cCharAt == '+' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        return AbstractC5868ln2.p0(40, sb.toString());
    }

    public static void y(InterfaceC2990b30 interfaceC2990b30, int i, long j, float f, float f2, float f3, float f4, float f5, int i2) throws Throwable {
        long j2;
        long j3;
        float f6 = (i2 & 16) != 0 ? 1.0f : f2;
        float f7 = (i2 & 32) != 0 ? 1.0f : f3;
        float f8 = (i2 & 64) != 0 ? 0.0f : f4;
        float f9 = (i2 & 128) != 0 ? 0.0f : f5;
        C8127uE c8127uE = (C8127uE) AbstractC8931xE.a.getValue();
        if (c8127uE == null) {
            return;
        }
        if (AbstractC8931xE.d.h() == 1) {
            C6613ob c6613ob = (C6613ob) AbstractC0450Ei.B(c8127uE.c, i);
            if (c6613ob == null) {
                return;
            }
            float f10 = ((0.07f * f8) + 1.0f) * f7 * f;
            long jA = R73.a((f / 2.0f) + C1935Sp1.e(j), ((f * 0.95f) + C1935Sp1.f(j)) - ((f8 * f) * 0.14f));
            C7398rW2 c7398rW2H = interfaceC2990b30.H();
            long jC = c7398rW2H.C();
            c7398rW2H.t().o();
            try {
                LW1 lw1 = (LW1) c7398rW2H.P;
                if (f9 != 0.0f) {
                    lw1.I(f9, jA);
                }
                long jA2 = Mf3.a(c6613ob.a.getWidth(), c6613ob.a.getHeight());
                long jA3 = Kf3.a(AbstractC7404rY0.l(C1935Sp1.e(jA) - (f10 / 2.0f)), AbstractC7404rY0.l(C1935Sp1.f(jA) - (0.95f * f10)));
                int iL = AbstractC7404rY0.l(f10);
                if (iL < 1) {
                    iL = 1;
                }
                int iL2 = AbstractC7404rY0.l(f10);
                if (iL2 < 1) {
                    iL2 = 1;
                }
                j3 = jC;
                try {
                    InterfaceC2990b30.j(interfaceC2990b30, c6613ob, 0L, jA2, jA3, Mf3.a(iL, iL2), AbstractC9316yf3.h(f6, 0.0f, 1.0f), null, 3, 448);
                    AbstractC3708dj.p(c7398rW2H, j3);
                } catch (Throwable th) {
                    th = th;
                    AbstractC3708dj.p(c7398rW2H, j3);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j3 = jC;
            }
        } else {
            C6613ob c6613ob2 = (C6613ob) AbstractC0450Ei.B(c8127uE.b, i);
            if (c6613ob2 == null) {
                return;
            }
            float fR = 1.716f * f * AbstractC6494o8.r(f8, 0.07f, 1.0f, f7);
            float f11 = 1.25f * fR;
            long jA4 = R73.a((f / 2.0f) + C1935Sp1.e(j), ((0.7f * f) + C1935Sp1.f(j)) - ((f8 * f) * 0.14f));
            float fE = C1935Sp1.e(jA4) - (fR / 2.0f);
            float f12 = C1935Sp1.f(jA4) - (0.6588f * f11);
            C7398rW2 c7398rW2H2 = interfaceC2990b30.H();
            long jC2 = c7398rW2H2.C();
            c7398rW2H2.t().o();
            try {
                LW1 lw2 = (LW1) c7398rW2H2.P;
                if (f9 != 0.0f) {
                    lw2.I(f9, jA4);
                }
                long jA5 = Mf3.a(c6613ob2.a.getWidth(), c6613ob2.a.getHeight());
                long jA6 = Kf3.a(AbstractC7404rY0.l(fE), AbstractC7404rY0.l(f12));
                int iL3 = AbstractC7404rY0.l(fR);
                if (iL3 < 1) {
                    iL3 = 1;
                }
                int iL4 = AbstractC7404rY0.l(f11);
                long jA7 = Mf3.a(iL3, iL4 < 1 ? 1 : iL4);
                float fH = AbstractC9316yf3.h(f6, 0.0f, 1.0f);
                j2 = jC2;
                try {
                    InterfaceC2990b30.j(interfaceC2990b30, c6613ob2, 0L, jA5, jA6, jA7, fH, null, 3, 448);
                    AbstractC3708dj.p(c7398rW2H2, j2);
                } catch (Throwable th3) {
                    th = th3;
                    AbstractC3708dj.p(c7398rW2H2, j2);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                j2 = jC2;
            }
        }
    }

    public static String z(String str) {
        return AbstractC8011tn2.r(URLEncoder.encode(str, "UTF-8"), "+", "%20", false);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    public YJ1 C(C4084f8 c4084f8, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int i;
        String str;
        C5412k6 c5412k6 = c4084f8.a;
        String string = AbstractC5868ln2.s0(c5412k6.g).toString();
        if (string.length() == 0) {
            String strF = c4084f8.f();
            if (AbstractC5868ln2.x(c5412k6.b.toLowerCase(Locale.ROOT), "api.deepseek.com", false)) {
                str = strF.equalsIgnoreCase("deepseek-flash") ? null : "deepseek-flash";
            }
            if (str == null) {
                str = "";
            }
            string = str;
        }
        if (string.length() == 0) {
            return null;
        }
        if (AbstractC8011tn2.o(c5412k6.g)) {
            PU1.g("AGENTIC eyes: none saved - using ", string, " on the brain's own server", interfaceC0139Bi0);
        }
        C3816e8 c3816e8 = c4084f8.c;
        if (!c3816e8.d) {
            interfaceC0139Bi0.k("AGENTIC eyes: model '" + string + "' is set but rule pack " + c3816e8 + " has no eyes entries - off this session");
            return null;
        }
        int[] iArrD = AbstractC0094Ax.D(2);
        int length = iArrD.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = iArrD[i2];
            if (PU1.a(i).equals(c5412k6.m)) {
                break;
            }
            i2++;
        }
        return new YJ1(11, M(this, c4084f8, string, 3, false, i == 0 ? 1 : i, AbstractC8011tn2.l(string, ":free", false) || string.equals("openrouter/free"), 0L, interfaceC0139Bi0, 64), c3816e8);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b9 -> B:15:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object D(com.getmaya.android.automation.MayaAccessibilityService r18, defpackage.InterfaceC4174fU r19) {
        /*
            r17 = this;
            r7 = r18
            r0 = r19
            r8 = 1
            boolean r1 = r0 instanceof defpackage.C6893pd1
            if (r1 == 0) goto L1b
            r1 = r0
            pd1 r1 = (defpackage.C6893pd1) r1
            int r2 = r1.W
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1b
            int r2 = r2 - r3
            r1.W = r2
            r9 = r17
        L19:
            r10 = r1
            goto L23
        L1b:
            pd1 r1 = new pd1
            r9 = r17
            r1.<init>(r9, r0)
            goto L19
        L23:
            java.lang.Object r0 = r10.U
            XU r11 = defpackage.XU.O
            int r1 = r10.W
            Gm0 r12 = defpackage.C0675Gm0.Y
            r13 = 0
            r14 = 3
            r15 = 2
            if (r1 == 0) goto L5b
            if (r1 == r8) goto L55
            if (r1 == r15) goto L4b
            if (r1 != r14) goto L43
            int r1 = r10.T
            int r2 = r10.S
            com.getmaya.android.automation.MayaAccessibilityService r3 = r10.R
            defpackage.Gg3.i(r0)
        L3f:
            r0 = r1
            r1 = r3
            goto Lbc
        L43:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4b:
            int r1 = r10.T
            int r2 = r10.S
            com.getmaya.android.automation.MayaAccessibilityService r3 = r10.R
            defpackage.Gg3.i(r0)
            goto La2
        L55:
            com.getmaya.android.automation.MayaAccessibilityService r1 = r10.R
            defpackage.Gg3.i(r0)
            goto L79
        L5b:
            defpackage.Gg3.i(r0)
            Xf r5 = new Xf
            r0 = 4
            r5.<init>(r7, r0)
            r10.R = r7
            r10.W = r8
            com.getmaya.android.automation.MayaAccessibilityService r0 = com.getmaya.android.automation.MayaAccessibilityService.V
            r3 = 250(0xfa, double:1.235E-321)
            r1 = 8000(0x1f40, double:3.9525E-320)
            r0 = r18
            r6 = r10
            java.lang.Object r0 = r0.b0(r1, r3, r5, r6)
            if (r0 != r11) goto L78
            return r11
        L78:
            r1 = r7
        L79:
            android.view.accessibility.AccessibilityNodeInfo r0 = (android.view.accessibility.AccessibilityNodeInfo) r0
            if (r0 == 0) goto L7e
            return r0
        L7e:
            r0 = 0
            r2 = r15
        L80:
            if (r0 >= r2) goto Lc5
            java.io.File r3 = defpackage.AbstractC3806e6.a
            int r3 = r0 + 1
            java.lang.String r4 = "YT nothing playable above the fold — scrolling ("
            java.lang.String r5 = ")"
            defpackage.AbstractC0094Ax.u(r4, r3, r5)
            r10.R = r1
            r10.S = r2
            r10.T = r0
            r10.W = r15
            java.lang.Object r3 = r12.T(r1, r10)
            if (r3 != r11) goto L9c
            return r11
        L9c:
            r16 = r1
            r1 = r0
            r0 = r3
            r3 = r16
        La2:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lab
            return r13
        Lab:
            r10.R = r3
            r10.S = r2
            r10.T = r1
            r10.W = r14
            r4 = 1200(0x4b0, double:5.93E-321)
            java.lang.Object r0 = defpackage.R03.b(r4, r10)
            if (r0 != r11) goto L3f
            return r11
        Lbc:
            android.view.accessibility.AccessibilityNodeInfo r3 = E(r1)
            if (r3 == 0) goto Lc3
            return r3
        Lc3:
            int r0 = r0 + r8
            goto L80
        Lc5:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0675Gm0.D(com.getmaya.android.automation.MayaAccessibilityService, fU):java.lang.Object");
    }

    public C8179uR I(Context context) {
        C8179uR c8179uR = C8179uR.f;
        if (c8179uR == null) {
            synchronized (this) {
                c8179uR = C8179uR.f;
                if (c8179uR == null) {
                    c8179uR = new C8179uR(context.getApplicationContext());
                    C8179uR.f = c8179uR;
                }
            }
        }
        return c8179uR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object J(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        C7428rd1 c7428rd1;
        C0675Gm0 c0675Gm0;
        if (interfaceC4174fU instanceof C7428rd1) {
            c7428rd1 = (C7428rd1) interfaceC4174fU;
            int i = c7428rd1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7428rd1.V = i - Integer.MIN_VALUE;
            } else {
                c7428rd1 = new C7428rd1(this, interfaceC4174fU);
            }
        } else {
            c7428rd1 = new C7428rd1(this, interfaceC4174fU);
        }
        Object objO = c7428rd1.T;
        XU xu = XU.O;
        int i2 = c7428rd1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                mayaAccessibilityService = c7428rd1.S;
                c0675Gm0 = c7428rd1.R;
                Gg3.i(objO);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objO);
            }
        }
        Gg3.i(objO);
        c7428rd1.R = this;
        c7428rd1.S = mayaAccessibilityService;
        c7428rd1.V = 1;
        objO = o(mayaAccessibilityService, c7428rd1);
        if (objO == xu) {
            return xu;
        }
        c0675Gm0 = this;
        if (!((Boolean) objO).booleanValue()) {
            return EnumC6357nd1.O;
        }
        AbstractC3806e6.c("YT pre-roll ad detected");
        c7428rd1.R = null;
        c7428rd1.S = null;
        c7428rd1.V = 2;
        objO = c0675Gm0.X(mayaAccessibilityService, EZ0.Z, c7428rd1);
        return objO == xu ? xu : objO;
    }

    public void P() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f0 < 2000) {
            return;
        }
        f0 = jElapsedRealtime;
        try {
            Thread thread = new Thread(new RunnableC9441z8(this), "wake-chime");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object T(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        C7696sd1 c7696sd1;
        if (interfaceC4174fU instanceof C7696sd1) {
            c7696sd1 = (C7696sd1) interfaceC4174fU;
            int i = c7696sd1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7696sd1.U = i - Integer.MIN_VALUE;
            } else {
                c7696sd1 = new C7696sd1(this, interfaceC4174fU);
            }
        } else {
            c7696sd1 = new C7696sd1(this, interfaceC4174fU);
        }
        Object objP = c7696sd1.S;
        XU xu = XU.O;
        int i2 = c7696sd1.U;
        if (i2 == 0) {
            Gg3.i(objP);
            c7696sd1.R = mayaAccessibilityService;
            c7696sd1.U = 1;
            objP = mayaAccessibilityService.P(true, c7696sd1);
            if (objP == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaAccessibilityService = c7696sd1.R;
            Gg3.i(objP);
        }
        MayaAccessibilityService mayaAccessibilityService2 = mayaAccessibilityService;
        if (((Boolean) objP).booleanValue()) {
            return Boolean.TRUE;
        }
        int iF = mayaAccessibilityService2.K().f();
        float fG = mayaAccessibilityService2.K().g() / 2.0f;
        float f = iF;
        return Boolean.valueOf(mayaAccessibilityService2.S(fG, f * 0.75f, fG, f * 0.25f, 300L));
    }

    public void U(Context context, C1662Pz0 c1662Pz0) {
        Integer num;
        B(context);
        String str = c1662Pz0.a;
        int iHashCode = str.hashCode() & 1048575;
        int i = 61100000 + iHashCode;
        XI1 xi1 = c1662Pz0.b;
        String str2 = xi1.b;
        if (AbstractC8011tn2.o(str2)) {
            str2 = xi1.a;
        }
        Intent intentAddFlags = new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "play_room").addFlags(335544320);
        intentAddFlags.putExtra("play_accept_invite", str);
        PendingIntent activity = PendingIntent.getActivity(context, i, intentAddFlags, 201326592);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, new Intent(context, (Class<?>) PlayActionReceiver.class).setAction("com.getmaya.android.play.DECLINE").putExtra("invite", str), 201326592);
        String str3 = c1662Pz0.f;
        String str4 = c1662Pz0.c;
        String strH = (str3 == null || (num = c1662Pz0.g) == null) ? AbstractC8765wc3.h(context, R.string.system_play_invite_text, new Object[0]) : AbstractC8765wc3.h(context, R.string.system_plobby_invite_text, H(context, str4), num.toString());
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_play");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_play_invite_title, str2, H(context, str4)));
        c0892Io1.f = C0892Io1.c(strH);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(strH);
        c0892Io1.e(c0684Go1);
        c0892Io1.k = 1;
        c0892Io1.t = "call";
        c0892Io1.d(16, true);
        c0892Io1.g = O(this, context, iHashCode + 61100001, "play_friends");
        C0164Bo1 c0164Bo1 = new C0164Bo1(AbstractC8765wc3.h(context, R.string.system_play_accept, new Object[0]), activity);
        AbstractC3672db3.f(c0164Bo1);
        c0892Io1.b.add(c0164Bo1.a());
        c0892Io1.a(0, AbstractC8765wc3.h(context, R.string.system_play_decline, new Object[0]), broadcast);
        c0892Io1.z = ((long) AbstractC9316yf3.i(c1662Pz0.e, 1, 120)) * 1000;
        AbstractC3672db3.e(context, c0892Io1, "maya_play");
        Notification notificationB = c0892Io1.b();
        try {
            NotificationManager notificationManagerN = N(context);
            if (notificationManagerN != null) {
                notificationManagerN.notify(i, notificationB);
            }
        } catch (Throwable unused) {
        }
    }

    public void V(Context context, XI1 xi1, String str, int i) {
        B(context);
        String str2 = xi1.a;
        int iHashCode = (str2.hashCode() & 1048575) + 61300000;
        String str3 = xi1.b;
        if (AbstractC8011tn2.o(str3)) {
            str3 = str2;
        }
        String strH = AbstractC8765wc3.h(context, R.string.system_play_message_title, str3);
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_play");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(strH);
        c0892Io1.f = C0892Io1.c(str);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(str);
        c0892Io1.e(c0684Go1);
        c0892Io1.j = i;
        c0892Io1.d(16, true);
        c0892Io1.g = O(this, context, iHashCode, "play_chat/".concat(str2));
        AbstractC3672db3.e(context, c0892Io1, "maya_play");
        Notification notificationB = c0892Io1.b();
        try {
            NotificationManager notificationManagerN = N(context);
            if (notificationManagerN != null) {
                notificationManagerN.notify(iHashCode, notificationB);
            }
        } catch (Throwable unused) {
        }
    }

    public void W(Context context, C7665sW1 c7665sW1) {
        String strH;
        B(context);
        String strH2 = H(context, c7665sW1.b);
        int iC = AbstractC0094Ax.C(c7665sW1.c);
        String str = c7665sW1.d;
        if (iC == 0) {
            strH = AbstractC8011tn2.o(str) ^ true ? AbstractC8765wc3.h(context, R.string.system_play_match_accepted_title, str) : AbstractC8765wc3.h(context, R.string.system_play_match_accepted_title_anon, new Object[0]);
        } else if (iC == 1) {
            strH = AbstractC8011tn2.o(str) ^ true ? AbstractC8765wc3.h(context, R.string.system_play_match_found_vs, str) : AbstractC8765wc3.h(context, R.string.system_play_match_found_title, new Object[0]);
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            strH = AbstractC8765wc3.h(context, R.string.system_plobby_started_title, new Object[0]);
        }
        String strH3 = AbstractC8765wc3.h(context, R.string.system_play_match_text, strH2);
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_play");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(strH);
        c0892Io1.f = C0892Io1.c(strH3);
        c0892Io1.k = 1;
        c0892Io1.t = "event";
        c0892Io1.d(16, true);
        c0892Io1.g = O(this, context, 61400000, "play_room");
        c0892Io1.z = 900000L;
        AbstractC3672db3.e(context, c0892Io1, "maya_play");
        Notification notificationB = c0892Io1.b();
        try {
            NotificationManager notificationManagerN = N(context);
            if (notificationManagerN != null) {
                notificationManagerN.notify(61400000, notificationB);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00fd -> B:48:0x0100). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:26:0x0092
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Enum X(com.getmaya.android.automation.MayaAccessibilityService r20, defpackage.InterfaceC0035Ai0 r21, defpackage.InterfaceC4174fU r22) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0675Gm0.X(com.getmaya.android.automation.MayaAccessibilityService, Ai0, fU):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object Z(InterfaceC4174fU interfaceC4174fU) {
        C8232ud1 c8232ud1;
        C0675Gm0 c0675Gm0;
        C0675Gm0 c0675Gm1;
        MayaAccessibilityService mayaAccessibilityService;
        C0675Gm0 c0675Gm2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        if (interfaceC4174fU instanceof C8232ud1) {
            c8232ud1 = (C8232ud1) interfaceC4174fU;
            int i = c8232ud1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8232ud1.V = i - Integer.MIN_VALUE;
            } else {
                c8232ud1 = new C8232ud1(this, interfaceC4174fU);
            }
        } else {
            c8232ud1 = new C8232ud1(this, interfaceC4174fU);
        }
        Object objA = c8232ud1.T;
        XU xu = XU.O;
        int i2 = c8232ud1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c0675Gm0 = c8232ud1.R;
                Gg3.i(objA);
            } else if (i2 == 2) {
                mayaAccessibilityService = c8232ud1.S;
                c0675Gm1 = c8232ud1.R;
                Gg3.i(objA);
                c8232ud1.R = c0675Gm1;
                c8232ud1.S = mayaAccessibilityService;
                c8232ud1.V = 3;
                objA = c0675Gm1.D(mayaAccessibilityService, c8232ud1);
                if (objA == xu) {
                    return xu;
                }
                c0675Gm2 = c0675Gm1;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objA;
                if (accessibilityNodeInfo == null) {
                    return Boolean.FALSE;
                }
                c8232ud1.R = null;
                c8232ud1.S = null;
                c8232ud1.V = 4;
                if (c0675Gm2.J(mayaAccessibilityService, c8232ud1) == xu) {
                    return xu;
                }
            } else {
                if (i2 == 3) {
                    mayaAccessibilityService = c8232ud1.S;
                    c0675Gm2 = c8232ud1.R;
                    Gg3.i(objA);
                    accessibilityNodeInfo = (AccessibilityNodeInfo) objA;
                    if (accessibilityNodeInfo == null && mayaAccessibilityService.h(accessibilityNodeInfo)) {
                        c8232ud1.R = null;
                        c8232ud1.S = null;
                        c8232ud1.V = 4;
                        if (c0675Gm2.J(mayaAccessibilityService, c8232ud1) == xu) {
                            return xu;
                        }
                    }
                    return Boolean.FALSE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
            return Boolean.TRUE;
        }
        Gg3.i(objA);
        C3775e c3775e = C3775e.a;
        c8232ud1.R = this;
        c8232ud1.V = 1;
        objA = C3775e.a.a(2500L, c8232ud1);
        if (objA == xu) {
            return xu;
        }
        c0675Gm0 = this;
        MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService2 == null) {
            return Boolean.FALSE;
        }
        c8232ud1.R = c0675Gm0;
        c8232ud1.S = mayaAccessibilityService2;
        c8232ud1.V = 2;
        if (R03.b(3000L, c8232ud1) == xu) {
            return xu;
        }
        c0675Gm1 = c0675Gm0;
        mayaAccessibilityService = mayaAccessibilityService2;
        c8232ud1.R = c0675Gm1;
        c8232ud1.S = mayaAccessibilityService;
        c8232ud1.V = 3;
        objA = c0675Gm1.D(mayaAccessibilityService, c8232ud1);
        if (objA == xu) {
            return xu;
        }
        c0675Gm2 = c0675Gm1;
        accessibilityNodeInfo = (AccessibilityNodeInfo) objA;
        if (accessibilityNodeInfo == null) {
            return Boolean.FALSE;
        }
        c8232ud1.R = null;
        c8232ud1.S = null;
        c8232ud1.V = 4;
        if (c0675Gm2.J(mayaAccessibilityService, c8232ud1) == xu) {
            return xu;
        }
        return Boolean.TRUE;
    }

    @Override // defpackage.InterfaceC7339rI
    public void a() {
    }

    @Override // defpackage.InterfaceC0202By
    public LQ b() {
        return null;
    }

    @Override // defpackage.InterfaceC1484Og2
    public boolean c(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.InterfaceC7339rI
    public void close() {
    }

    @Override // defpackage.InterfaceC7339rI
    public void d(String str) {
    }

    @Override // defpackage.InterfaceC0202By
    public void e(LQ lq) {
    }

    @Override // defpackage.InterfaceC0202By
    public void f() {
    }

    @Override // defpackage.InterfaceC5336jo2
    public void g(C5069io2 c5069io2) {
        c5069io2.clear();
    }

    @Override // defpackage.KM1
    public Object get() {
        return C1190Ll.f;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(InterfaceC1313Mq.class, Executor.class)));
    }

    @Override // defpackage.InterfaceC0202By
    public Rect j() {
        return new Rect();
    }

    @Override // defpackage.InterfaceC0202By
    public void k(int i) {
    }

    @Override // defpackage.InterfaceC0202By
    public InterfaceFutureC7364rO0 m(int i, int i2, ArrayList arrayList) {
        return Z03.f(Collections.emptyList());
    }

    @Override // defpackage.InterfaceC0202By
    public void n(C5946m52 c5946m52) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        C6625od1 c6625od1;
        C0675Gm0 c0675Gm0;
        if (interfaceC4174fU instanceof C6625od1) {
            c6625od1 = (C6625od1) interfaceC4174fU;
            int i = c6625od1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6625od1.V = i - Integer.MIN_VALUE;
            } else {
                c6625od1 = new C6625od1(this, interfaceC4174fU);
            }
        } else {
            c6625od1 = new C6625od1(this, interfaceC4174fU);
        }
        Object obj = c6625od1.T;
        XU xu = XU.O;
        int i2 = c6625od1.V;
        if (i2 == 0) {
            Gg3.i(obj);
            c6625od1.R = this;
            c6625od1.S = mayaAccessibilityService;
            c6625od1.V = 1;
            if (R03.b(1400L, c6625od1) == xu) {
                return xu;
            }
            c0675Gm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaAccessibilityService = c6625od1.S;
            c0675Gm0 = c6625od1.R;
            Gg3.i(obj);
        }
        c0675Gm0.getClass();
        return Boolean.valueOf(q(mayaAccessibilityService));
    }

    @Override // defpackage.InterfaceC5336jo2
    public boolean p(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.O) {
            case 12:
                return "ReferentialEqualityPolicy";
            default:
                return super.toString();
        }
    }

    public void x(InterfaceC4343g60 interfaceC4343g60) {
        C1285Mj c1285Mj = C1285Mj.a;
        AE0 ae0 = (AE0) interfaceC4343g60;
        ae0.b(AbstractC9356yp.class, c1285Mj);
        ae0.b(C8536vl.class, c1285Mj);
        C1597Pj c1597Pj = C1597Pj.a;
        ae0.b(AbstractC5233jR0.class, c1597Pj);
        ae0.b(C2437Xl.class, c1597Pj);
        C1389Nj c1389Nj = C1389Nj.a;
        ae0.b(AbstractC5196jI.class, c1389Nj);
        ae0.b(C0254Cl.class, c1389Nj);
        C1182Lj c1182Lj = C1182Lj.a;
        ae0.b(T9.class, c1182Lj);
        ae0.b(C6393nl.class, c1182Lj);
        C1493Oj c1493Oj = C1493Oj.a;
        ae0.b(AbstractC4431gR0.class, c1493Oj);
        ae0.b(C2333Wl.class, c1493Oj);
        C1701Qj c1701Qj = C1701Qj.a;
        ae0.b(AbstractC4797hn1.class, c1701Qj);
        ae0.b(C3185bm.class, c1701Qj);
    }
}
