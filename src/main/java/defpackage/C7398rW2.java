package defpackage;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Rational;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.core.graphics.drawable.IconCompat;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import com.getmaya.android.R;
import java.io.File;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: rW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7398rW2 implements InterfaceC8896x60, InterfaceC4343g60, InterfaceC9385yw0, InterfaceC3496cx {
    public static volatile C7398rW2 S;
    public static volatile C7398rW2 W;
    public static volatile C7398rW2 Y;
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;
    public Object R;
    public static final Object T = new Object();
    public static final C8548vo U = new C8548vo(0);
    public static final H53 V = new H53(25);
    public static final C8128uE0 X = new C8128uE0();
    public static final TZ2 Z = new TZ2(3);

    public /* synthetic */ C7398rW2(int i, Serializable serializable, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = serializable;
    }

    public static void J(C7398rW2 c7398rW2, C6586oU1 c6586oU1, C5273jb c5273jb, Object obj) {
        c7398rW2.getClass();
        c5273jb.getClass();
        C2529Yi c2529Yi = new C2529Yi(c6586oU1);
        synchronized (((C8128uE0) c7398rW2.R)) {
            try {
                if (obj == null) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ZW M(C7398rW2 c7398rW2, UW1 uw1, boolean z, float f, int i, boolean z2, String str) {
        Long l;
        long j;
        String str2 = "";
        c7398rW2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c7398rW2.Q) {
            Iterator it = c7398rW2.H().iterator();
            if (it.hasNext()) {
                Long lValueOf = Long.valueOf(((ZW) it.next()).a);
                while (it.hasNext()) {
                    Long lValueOf2 = Long.valueOf(((ZW) it.next()).a);
                    if (lValueOf.compareTo(lValueOf2) < 0) {
                        lValueOf = lValueOf2;
                    }
                }
                l = lValueOf;
            } else {
                l = null;
            }
            long jLongValue = l != null ? l.longValue() : 0L;
            j = jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1;
        }
        ZW zw = new ZW(j, jCurrentTimeMillis, uw1.g.name(), uw1.a, uw1.b, uw1.c, uw1.d, uw1.e, uw1.h, z, f, i, uw1.i, z2, str, uw1.j, str2, 131072);
        synchronized (c7398rW2.Q) {
            try {
                List listH = c7398rW2.H();
                listH.add(zw);
                while (listH.size() > 200) {
                    listH.remove(0);
                }
                c7398rW2.Q(listH);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zw;
    }

    public static boolean k(Editable editable, KeyEvent keyEvent, boolean z) {
        C4657hG2[] c4657hG2Arr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c4657hG2Arr = (C4657hG2[]) editable.getSpans(selectionStart, selectionEnd, C4657hG2.class)) != null && c4657hG2Arr.length > 0) {
            for (C4657hG2 c4657hG2 : c4657hG2Arr) {
                int spanStart = editable.getSpanStart(c4657hG2);
                int spanEnd = editable.getSpanEnd(c4657hG2);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static C7398rW2 y(Context context) {
        if (S == null) {
            synchronized (T) {
                try {
                    if (S == null) {
                        S = new C7398rW2(context, 1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return S;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    public InterfaceC9164y60 A(int i) {
        C0878Il c0878Il;
        int i2;
        String str;
        int i3;
        int i4;
        C0878Il c0878Il2;
        C0774Hl c0774HlE;
        HashMap map = (HashMap) this.R;
        if (map.containsKey(Integer.valueOf(i))) {
            return (InterfaceC9164y60) map.get(Integer.valueOf(i));
        }
        InterfaceC8896x60 interfaceC8896x60 = (InterfaceC8896x60) this.P;
        if (!interfaceC8896x60.o(i)) {
            return null;
        }
        InterfaceC9164y60 interfaceC9164y60J = interfaceC8896x60.j(i);
        if (interfaceC9164y60J == null) {
            c0774HlE = null;
        } else {
            ArrayList arrayList = new ArrayList(interfaceC9164y60J.c());
            Iterator it = interfaceC9164y60J.c().iterator();
            do {
                if (!it.hasNext()) {
                    c0878Il = null;
                    break;
                }
                c0878Il = (C0878Il) it.next();
            } while (c0878Il.j != 0);
            if (c0878Il == null) {
                c0878Il2 = null;
            } else {
                if (1 != c0878Il.j) {
                    i2 = 5;
                    str = "video/hevc";
                    i3 = 2;
                } else {
                    i2 = c0878Il.a;
                    str = c0878Il.b;
                    i3 = c0878Il.g;
                }
                String str2 = str;
                int i5 = i3;
                int i6 = i2;
                int i7 = c0878Il.c;
                int i8 = c0878Il.h;
                if (10 == i8) {
                    i4 = i7;
                } else {
                    int iDoubleValue = (int) (new Rational(10, i8).doubleValue() * ((double) i7));
                    if (AbstractC5045ii3.a(3, "BackupHdrProfileEncoderProfilesProvider")) {
                        String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i7), 10, Integer.valueOf(i8), Integer.valueOf(iDoubleValue));
                    }
                    i4 = iDoubleValue;
                }
                c0878Il2 = new C0878Il(i6, str2, i4, c0878Il.d, c0878Il.e, c0878Il.f, i5, 10, c0878Il.i, 1);
            }
            C0878Il c0878Il3 = (C0878Il) ((InterfaceC1075Ki0) this.Q).apply(c0878Il2);
            if (c0878Il3 != null) {
                arrayList.add(c0878Il3);
            }
            if (arrayList.isEmpty()) {
                c0774HlE = null;
            } else {
                c0774HlE = C0774Hl.e(interfaceC9164y60J.d(), interfaceC9164y60J.a(), arrayList, interfaceC9164y60J.b());
            }
        }
        map.put(Integer.valueOf(i), c0774HlE);
        return c0774HlE;
    }

    public InterfaceC9164y60 B(int i) {
        Set set;
        HashMap map = (HashMap) this.R;
        if (map.containsKey(Integer.valueOf(i))) {
            return (InterfaceC9164y60) map.get(Integer.valueOf(i));
        }
        InterfaceC8896x60 interfaceC8896x60 = (InterfaceC8896x60) this.P;
        C0774Hl c0774HlE = null;
        if (interfaceC8896x60.o(i)) {
            InterfaceC9164y60 interfaceC9164y60J = interfaceC8896x60.j(i);
            if (interfaceC9164y60J != null) {
                ArrayList arrayList = new ArrayList();
                for (C0878Il c0878Il : interfaceC9164y60J.c()) {
                    HashMap map2 = Z30.a;
                    W30 w30 = (W30) this.Q;
                    Set set2 = (Set) map2.get(Integer.valueOf(w30.b));
                    if (set2 != null && set2.contains(Integer.valueOf(c0878Il.h)) && (set = (Set) Z30.b.get(Integer.valueOf(w30.a))) != null && set.contains(Integer.valueOf(c0878Il.j))) {
                        arrayList.add(c0878Il);
                    }
                }
                if (!arrayList.isEmpty()) {
                    c0774HlE = C0774Hl.e(interfaceC9164y60J.d(), interfaceC9164y60J.a(), arrayList, interfaceC9164y60J.b());
                }
            }
            map.put(Integer.valueOf(i), c0774HlE);
        }
        return c0774HlE;
    }

    public long C() {
        return ((C4898iA) this.R).O.d;
    }

    public void D(String str) {
        ((Number) ((InterfaceC0035Ai0) this.P).a()).longValue();
        ((C7191qj1) this.R).getClass();
        List listD0 = AbstractC5868ln2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            if (size == 1) {
                int i = PV2.l;
                Hg3.a((String) arrayList.get(0));
            } else {
                int i2 = PV2.l;
                Hg3.a((String) AbstractC1329Mu.d(arrayList, 2));
                Hg3.a((String) arrayList.get(arrayList.size() - 1));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0330  */
    /* JADX WARN: Code duplicated, block: B:275:0x0327 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v160 */
    /* JADX WARN: Type inference failed for: r0v161 */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v163 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v88, types: [int] */
    public boolean E() {
        C1234Lw0 c1234Lw0;
        Bundle bundle;
        int identifier;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        Long lValueOf;
        long[] jArr;
        int[] iArr;
        char c;
        ?? r0;
        Bitmap bitmapCreateScaledBitmap;
        IconCompat iconCompat;
        IconCompat iconCompat2;
        int i;
        if (((C2659Zo1) this.R).k("gcm.n.noui")) {
            return true;
        }
        Context context = (Context) this.Q;
        if (!((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strQ = ((C2659Zo1) this.R).q("gcm.n.image");
        if (TextUtils.isEmpty(strQ)) {
            c1234Lw0 = null;
        } else {
            try {
                c1234Lw0 = new C1234Lw0(new URL(strQ));
            } catch (MalformedURLException unused) {
                c1234Lw0 = null;
            }
        }
        if (c1234Lw0 != null) {
            ExecutorService executorService = (ExecutorService) this.P;
            C2272Vv2 c2272Vv2 = new C2272Vv2();
            c1234Lw0.P = executorService.submit(new RunnableC6485o60(14, c1234Lw0, c2272Vv2));
            c1234Lw0.Q = c2272Vv2.a;
        }
        Context context2 = (Context) this.Q;
        C2659Zo1 c2659Zo1 = (C2659Zo1) this.R;
        AtomicInteger atomicInteger = ZM.a;
        try {
            ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
        }
        Bundle bundle2 = bundle;
        String strQ2 = c2659Zo1.q("gcm.n.android_channel_id");
        try {
            if (context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 0).targetSdkVersion < 26) {
                strQ2 = null;
            } else {
                NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strQ2) || notificationManager.getNotificationChannel(strQ2) == null) {
                    strQ2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (TextUtils.isEmpty(strQ2) || notificationManager.getNotificationChannel(strQ2) == null) {
                        strQ2 = "fcm_fallback_notification_channel";
                        if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                            int identifier2 = context2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context2.getPackageName());
                            notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", identifier2 == 0 ? "Misc" : context2.getString(identifier2), 3));
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        C0892Io1 c0892Io1 = new C0892Io1(context2, strQ2);
        String strO = c2659Zo1.o(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strO)) {
            c0892Io1.e = C0892Io1.c(strO);
        }
        String strO2 = c2659Zo1.o(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strO2)) {
            c0892Io1.f = C0892Io1.c(strO2);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(strO2);
            c0892Io1.e(c0684Go1);
        }
        String strQ3 = c2659Zo1.q("gcm.n.icon");
        if (TextUtils.isEmpty(strQ3) || (((identifier = resources.getIdentifier(strQ3, "drawable", packageName)) == 0 || !ZM.a(resources, identifier)) && ((identifier = resources.getIdentifier(strQ3, "mipmap", packageName)) == 0 || !ZM.a(resources, identifier)))) {
            identifier = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (identifier == 0 || !ZM.a(resources, identifier)) {
                try {
                    identifier = packageManager.getApplicationInfo(packageName, 0).icon;
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.toString();
                }
            }
            if (identifier == 0 || !ZM.a(resources, identifier)) {
                identifier = 17301651;
            }
        }
        c0892Io1.B.icon = identifier;
        String strQ4 = c2659Zo1.q("gcm.n.sound2");
        if (TextUtils.isEmpty(strQ4)) {
            strQ4 = c2659Zo1.q("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strQ4)) {
            defaultUri = null;
        } else if ("default".equals(strQ4) || resources.getIdentifier(strQ4, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strQ4);
        }
        if (defaultUri != null) {
            Notification notification = c0892Io1.B;
            notification.sound = defaultUri;
            notification.audioStreamType = -1;
            notification.audioAttributes = AbstractC0788Ho1.a(AbstractC0788Ho1.e(AbstractC0788Ho1.c(AbstractC0788Ho1.b(), 4), 5));
        }
        String strQ5 = c2659Zo1.q("gcm.n.click_action");
        if (TextUtils.isEmpty(strQ5)) {
            String strQ6 = c2659Zo1.q("gcm.n.link_android");
            if (TextUtils.isEmpty(strQ6)) {
                strQ6 = c2659Zo1.q("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strQ6) ? Uri.parse(strQ6) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
            }
        } else {
            launchIntentForPackage = new Intent(strQ5);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        AtomicInteger atomicInteger2 = ZM.a;
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle3 = (Bundle) c2659Zo1.P;
            Bundle bundle4 = new Bundle(bundle3);
            for (String str : bundle3.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle4.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle4);
            if (c2659Zo1.k("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", c2659Zo1.t());
            }
            activity = PendingIntent.getActivity(context2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        c0892Io1.g = activity;
        PendingIntent broadcast = !c2659Zo1.k("google.c.a.e") ? null : PendingIntent.getBroadcast(context2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(c2659Zo1.t())), 1140850688);
        if (broadcast != null) {
            c0892Io1.B.deleteIntent = broadcast;
        }
        String strQ7 = c2659Zo1.q("gcm.n.color");
        if (TextUtils.isEmpty(strQ7)) {
            i = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i != 0) {
                numValueOf = Integer.valueOf(JT.a(context2, i));
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strQ7));
            } catch (IllegalArgumentException unused3) {
                i = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i != 0) {
                    try {
                        numValueOf = Integer.valueOf(JT.a(context2, i));
                    } catch (Resources.NotFoundException unused4) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            c0892Io1.v = numValueOf.intValue();
        }
        c0892Io1.d(16, !c2659Zo1.k("gcm.n.sticky"));
        c0892Io1.s = c2659Zo1.k("gcm.n.local_only");
        String strQ8 = c2659Zo1.q("gcm.n.ticker");
        if (strQ8 != null) {
            c0892Io1.B.tickerText = C0892Io1.c(strQ8);
        }
        Integer numL = c2659Zo1.l("gcm.n.notification_priority");
        if (numL == null || numL.intValue() < -2 || numL.intValue() > 2) {
            numL = null;
        }
        if (numL != null) {
            c0892Io1.k = numL.intValue();
        }
        Integer numL2 = c2659Zo1.l("gcm.n.visibility");
        if (numL2 == null || numL2.intValue() < -1 || numL2.intValue() > 1) {
            numL2 = null;
        }
        if (numL2 != null) {
            c0892Io1.w = numL2.intValue();
        }
        Integer numL3 = c2659Zo1.l("gcm.n.notification_count");
        if (numL3 == null || numL3.intValue() < 0) {
            numL3 = null;
        }
        if (numL3 != null) {
            c0892Io1.j = numL3.intValue();
        }
        String strQ9 = c2659Zo1.q("gcm.n.event_time");
        if (TextUtils.isEmpty(strQ9)) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(strQ9));
            } catch (NumberFormatException unused5) {
                C2659Zo1.x("gcm.n.event_time");
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            c0892Io1.l = true;
            c0892Io1.B.when = lValueOf.longValue();
        }
        JSONArray jSONArrayN = c2659Zo1.n("gcm.n.vibrate_timings");
        if (jSONArrayN == null) {
            jArr = null;
        } else {
            try {
                if (jSONArrayN.length() <= 1) {
                    throw new JSONException("vibrateTimings have invalid length");
                }
                int length = jSONArrayN.length();
                jArr = new long[length];
                for (int i2 = 0; i2 < length; i2++) {
                    jArr[i2] = jSONArrayN.optLong(i2);
                }
            } catch (NumberFormatException | JSONException unused6) {
                jSONArrayN.toString();
                jArr = null;
            }
        }
        if (jArr != null) {
            c0892Io1.B.vibrate = jArr;
        }
        JSONArray jSONArrayN2 = c2659Zo1.n("gcm.n.light_settings");
        if (jSONArrayN2 == null) {
            iArr = null;
        } else {
            iArr = new int[3];
            try {
                if (jSONArrayN2.length() != 3) {
                    throw new JSONException("lightSettings don't have all three fields");
                }
                int color = Color.parseColor(jSONArrayN2.optString(0));
                if (color == -16777216) {
                    throw new IllegalArgumentException("Transparent color is invalid");
                }
                iArr[0] = color;
                iArr[1] = jSONArrayN2.optInt(1);
                iArr[2] = jSONArrayN2.optInt(2);
            } catch (IllegalArgumentException e3) {
                jSONArrayN2.toString();
                e3.getMessage();
                iArr = null;
            } catch (JSONException unused7) {
                jSONArrayN2.toString();
                iArr = null;
            }
        }
        if (iArr != null) {
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            Notification notification2 = c0892Io1.B;
            notification2.ledARGB = i3;
            notification2.ledOnMS = i4;
            notification2.ledOffMS = i5;
            notification2.flags = ((i4 == 0 || i5 == 0) ? 0 : 1) | ((-2) & notification2.flags);
        }
        boolean zK = c2659Zo1.k("gcm.n.default_sound");
        ?? r1 = zK;
        if (c2659Zo1.k("gcm.n.default_vibrate_timings")) {
            r1 = (zK ? 1 : 0) | 2;
        }
        if (c2659Zo1.k("gcm.n.default_light_settings")) {
            c = 4;
            r0 = (r1 == true ? 1 : 0) | 4;
        } else {
            c = 4;
            r0 = r1;
        }
        Notification notification3 = c0892Io1.B;
        notification3.defaults = r0;
        if ((r0 & c) != 0) {
            notification3.flags |= 1;
        }
        String strQ10 = c2659Zo1.q("gcm.n.tag");
        if (TextUtils.isEmpty(strQ10)) {
            strQ10 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str2 = strQ10;
        if (c1234Lw0 != null) {
            try {
                C8795wi3 c8795wi3 = c1234Lw0.Q;
                Je3.h(c8795wi3);
                Bitmap bitmap = (Bitmap) W83.e(c8795wi3, 5L, TimeUnit.SECONDS);
                if (bitmap == null) {
                    iconCompat = null;
                } else {
                    if (Build.VERSION.SDK_INT >= 27) {
                        bitmapCreateScaledBitmap = bitmap;
                    } else {
                        Resources resources2 = c0892Io1.a.getResources();
                        int dimensionPixelSize = resources2.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                        int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                        if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                            double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                        } else {
                            bitmapCreateScaledBitmap = bitmap;
                        }
                    }
                    PorterDuff.Mode mode = IconCompat.k;
                    bitmapCreateScaledBitmap.getClass();
                    iconCompat = new IconCompat(1);
                    iconCompat.b = bitmapCreateScaledBitmap;
                }
                c0892Io1.i = iconCompat;
                C0580Fo1 c0580Fo1 = new C0580Fo1();
                if (bitmap == null) {
                    iconCompat2 = null;
                } else {
                    iconCompat2 = new IconCompat(1);
                    iconCompat2.b = bitmap;
                }
                c0580Fo1.P = iconCompat2;
                c0580Fo1.Q = null;
                c0580Fo1.R = true;
                c0892Io1.e(c0580Fo1);
            } catch (InterruptedException unused8) {
                c1234Lw0.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e4) {
                Objects.toString(e4.getCause());
            } catch (TimeoutException unused9) {
                c1234Lw0.close();
            }
        }
        ((NotificationManager) ((Context) this.Q).getSystemService("notification")).notify(str2, 0, c0892Io1.b());
        return true;
    }

    public boolean F(CharSequence charSequence, int i, int i2, C4389gG2 c4389gG2) {
        if ((c4389gG2.c & 3) == 0) {
            InterfaceC5944m50 interfaceC5944m50 = (InterfaceC5944m50) this.R;
            C2519Yf1 c2519Yf1C = c4389gG2.c();
            int iA = c2519Yf1C.a(8);
            if (iA != 0) {
                ((ByteBuffer) c2519Yf1C.R).getShort(iA + c2519Yf1C.O);
            }
            C6596oX c6596oX = (C6596oX) interfaceC5944m50;
            c6596oX.getClass();
            ThreadLocal threadLocal = C6596oX.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = c6596oX.a;
            String string = sb.toString();
            int i3 = AbstractC5107iy1.a;
            boolean zA = AbstractC4841hy1.a(textPaint, string);
            int i4 = c4389gG2.c & 4;
            c4389gG2.c = zA ? i4 | 2 : i4 | 1;
        }
        return (c4389gG2.c & 3) == 2;
    }

    public ArrayList G() {
        ArrayList arrayList;
        synchronized (this.R) {
            JSONObject jSONObjectL = L();
            C5954m70 c5954m70 = KU2.b0;
            arrayList = new ArrayList();
            c5954m70.getClass();
            C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
            while (c2974b0.hasNext()) {
                KU2 ku2 = (KU2) c2974b0.next();
                JSONObject jSONObjectOptJSONObject = jSONObjectL.optJSONObject(ku2.O);
                JU2 ju2 = null;
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("s");
                    if (!AbstractC8011tn2.o(strOptString) && new File((File) this.P, ku2.a()).exists()) {
                        ju2 = new JU2(ku2, strOptString, jSONObjectOptJSONObject.optLong("at"));
                    }
                }
                if (ju2 != null) {
                    arrayList.add(ju2);
                }
            }
        }
        return arrayList;
    }

    public List H() {
        ArrayList arrayList;
        int i;
        long j;
        int i2;
        ArrayList arrayList2;
        HashSet hashSet;
        int i3;
        Object nu1;
        Object nu2;
        EnumC3910eV enumC3910eV;
        List list = (List) this.R;
        if (list != null) {
            return list;
        }
        ArrayList arrayList3 = new ArrayList();
        File file = (File) this.P;
        try {
            if (file.exists()) {
                JSONArray jSONArray = new JSONArray(AbstractC3946ed0.m(file));
                int length = jSONArray.length();
                int i4 = 0;
                while (i4 < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i4);
                    long jOptLong = jSONObject.optLong("id");
                    long jOptLong2 = jSONObject.optLong("ts");
                    String strOptString = jSONObject.optString("regime", "SOLO");
                    try {
                        nu1 = TW1.valueOf(jSONObject.optString("action", "SUPPRESS"));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj = TW1.SUPPRESS;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    TW1 tw1 = (TW1) nu1;
                    JSONArray jSONArray2 = jSONArray;
                    float fOptDouble = (float) jSONObject.optDouble("pDirect", 0.0d);
                    int i5 = length;
                    int i6 = i4;
                    float fOptDouble2 = (float) jSONObject.optDouble("alpha", 0.0d);
                    arrayList = arrayList3;
                    try {
                        float fOptDouble3 = (float) jSONObject.optDouble("pFinal", 0.0d);
                        float fOptDouble4 = (float) jSONObject.optDouble("tau", 0.0d);
                        float fOptDouble5 = (float) jSONObject.optDouble("e", 0.0d);
                        i = 0;
                        try {
                            boolean zOptBoolean = jSONObject.optBoolean("owner", false);
                            float fOptDouble6 = (float) jSONObject.optDouble("name", 0.0d);
                            int iOptInt = jSONObject.optInt("dur", 0);
                            boolean zOptBoolean2 = jSONObject.optBoolean("hard", false);
                            boolean zOptBoolean3 = jSONObject.optBoolean("gist", false);
                            String strOptString2 = jSONObject.optString("scorer", "");
                            String strOptString3 = jSONObject.optString("reason", "");
                            String strOptString4 = jSONObject.optString("snippet", "");
                            String strOptString5 = jSONObject.optString("fix", "");
                            if (strOptString5.length() <= 0) {
                                strOptString5 = null;
                            }
                            if (strOptString5 != null) {
                                try {
                                    nu2 = EnumC3910eV.valueOf(strOptString5);
                                } catch (Throwable th2) {
                                    nu2 = new NU1(th2);
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                enumC3910eV = (EnumC3910eV) nu2;
                            } else {
                                enumC3910eV = null;
                            }
                            arrayList.add(new ZW(jOptLong, jOptLong2, strOptString, tw1, fOptDouble, fOptDouble2, fOptDouble3, fOptDouble4, fOptDouble5, zOptBoolean, fOptDouble6, iOptInt, zOptBoolean2, zOptBoolean3, strOptString2, strOptString3, strOptString4, enumC3910eV));
                            arrayList3 = arrayList;
                            jSONArray = jSONArray2;
                            length = i5;
                            i4 = i6 + 1;
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                }
                arrayList = arrayList3;
                i = 0;
            } else {
                arrayList = arrayList3;
                i = 0;
            }
        } catch (Exception unused3) {
            arrayList = arrayList3;
        }
        HashSet hashSet2 = new HashSet(arrayList.size());
        int size = arrayList.size();
        long j2 = 0;
        int i7 = i;
        while (i7 < size) {
            ZW zw = (ZW) arrayList.get(i7);
            if (hashSet2.add(Long.valueOf(zw.a))) {
                long j3 = zw.a;
                if (j3 > j2) {
                    j2 = j3;
                }
                j = j2;
                arrayList2 = arrayList;
                hashSet = hashSet2;
                i3 = i;
                i2 = i7;
            } else {
                long j4 = j2 + 1;
                long j5 = (262142 & 1) != 0 ? zw.a : j4;
                long j6 = zw.b;
                String str = zw.c;
                TW1 tw2 = zw.d;
                float f = zw.e;
                float f2 = zw.f;
                float f3 = zw.g;
                float f4 = zw.h;
                float f5 = zw.i;
                boolean z = zw.j;
                HashSet hashSet3 = hashSet2;
                float f6 = zw.k;
                j = j4;
                int i8 = zw.l;
                boolean z2 = zw.m;
                int i9 = i7;
                boolean z3 = zw.n;
                ArrayList arrayList4 = arrayList;
                String str2 = zw.o;
                String str3 = zw.p;
                String str4 = zw.q;
                EnumC3910eV enumC3910eV2 = (262142 & 131072) != 0 ? zw.r : null;
                zw.getClass();
                ZW zw2 = new ZW(j5, j6, str, tw2, f, f2, f3, f4, f5, z, f6, i8, z2, z3, str2, str3, str4, enumC3910eV2);
                i2 = i9;
                arrayList2 = arrayList4;
                arrayList2.set(i2, zw2);
                hashSet = hashSet3;
                hashSet.add(Long.valueOf(j));
                i3 = 1;
            }
            i7 = i2 + 1;
            i = i3;
            arrayList = arrayList2;
            hashSet2 = hashSet;
            size = size;
            j2 = j;
        }
        List list2 = arrayList;
        this.R = list2;
        if (i != 0) {
            Q(list2);
        }
        return list2;
    }

    public Object I(CharSequence charSequence, int i, int i2, int i3, boolean z, A50 a50) {
        char c;
        C2892ag1 c2892ag1 = null;
        D50 d50 = new D50((C2892ag1) ((C6956pr2) this.Q).R, false, null);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i4 = 0;
        boolean zB = true;
        int iCharCount = i;
        int i5 = iCharCount;
        while (iCharCount < i2 && i4 < i3 && zB) {
            SparseArray sparseArray = ((C2892ag1) d50.f).a;
            C2892ag1 c2892ag2 = sparseArray == null ? c2892ag1 : (C2892ag1) sparseArray.get(iCodePointAt);
            if (d50.b == 2) {
                if (c2892ag2 != null) {
                    d50.f = c2892ag2;
                    d50.d++;
                } else {
                    if (iCodePointAt == 65038) {
                        d50.c();
                    } else if (iCodePointAt != 65039) {
                        C2892ag1 c2892ag3 = (C2892ag1) d50.f;
                        if (c2892ag3.b != null) {
                            if (d50.d != 1) {
                                d50.g = c2892ag3;
                                d50.c();
                            } else if (d50.d()) {
                                d50.g = (C2892ag1) d50.f;
                                d50.c();
                            } else {
                                d50.c();
                            }
                            c = 3;
                        } else {
                            d50.c();
                        }
                    }
                    c = 1;
                }
                c = 2;
            } else if (c2892ag2 == null) {
                d50.c();
                c = 1;
            } else {
                d50.b = 2;
                d50.f = c2892ag2;
                d50.d = 1;
                c = 2;
            }
            d50.c = iCodePointAt;
            if (c != 1) {
                if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !F(charSequence, i5, iCharCount, ((C2892ag1) d50.g).b)) {
                        zB = a50.b(charSequence, i5, iCharCount, ((C2892ag1) d50.g).b);
                        i4++;
                    }
                }
                c2892ag1 = null;
            } else {
                iCharCount = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                if (iCharCount < i2) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                }
            }
            i5 = iCharCount;
            c2892ag1 = null;
        }
        if (d50.b == 2 && ((C2892ag1) d50.f).b != null && ((d50.d > 1 || d50.d()) && i4 < i3 && zB && (z || !F(charSequence, i5, iCharCount, ((C2892ag1) d50.f).b)))) {
            a50.b(charSequence, i5, iCharCount, ((C2892ag1) d50.f).b);
        }
        return a50.a();
    }

    public String K(KU2 ku2) {
        Object nu1;
        String str;
        synchronized (this.R) {
            File file = new File((File) this.P, ku2.a());
            if (file.exists()) {
                try {
                    nu1 = AbstractC3946ed0.m(file);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = "";
                }
                str = (String) nu1;
            } else {
                str = "";
            }
        }
        return str;
    }

    public JSONObject L() {
        Object nu1;
        File file = (File) this.Q;
        try {
            nu1 = file.exists() ? new JSONObject(AbstractC3946ed0.m(file)) : new JSONObject();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new JSONObject();
        }
        return (JSONObject) nu1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object N(String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) {
        L00 l00;
        if (interfaceC4174fU instanceof L00) {
            l00 = (L00) interfaceC4174fU;
            int i = l00.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                l00.T = i - Integer.MIN_VALUE;
            } else {
                l00 = new L00(this, interfaceC4174fU);
            }
        } else {
            l00 = new L00(this, interfaceC4174fU);
        }
        Object objH = l00.R;
        XU xu = XU.O;
        int i2 = l00.T;
        if (i2 == 0) {
            Gg3.i(objH);
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c("documentRevise", new C5911ly1("title", str2), new C5911ly1("kind", str), new C5911ly1("instructions", str4), new C5911ly1("current", str3));
            if (strC == null) {
                return H00.b;
            }
            String strG = AbstractC6136mn2.g(strC);
            l00.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new K00(this, strG, null), l00);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        String str5 = (String) objH;
        return str5 != null ? new I00(str5) : H00.a;
    }

    public void O(float[] fArr, float[] fArr2, boolean z) {
        for (int i = 0; i < 512; i++) {
            int i2 = ((int[]) this.P)[i];
            if (i2 > i) {
                float f = fArr[i];
                fArr[i] = fArr[i2];
                fArr[i2] = f;
                float f2 = fArr2[i];
                fArr2[i] = fArr2[i2];
                fArr2[i2] = f2;
            }
        }
        for (int i3 = 2; i3 <= 512; i3 <<= 1) {
            int i4 = i3 / 2;
            int i5 = 512 / i3;
            for (int i6 = 0; i6 < 512; i6 += i3) {
                for (int i7 = 0; i7 < i4; i7++) {
                    int i8 = i7 * i5;
                    float f3 = ((float[]) this.Q)[i8];
                    float[] fArr3 = (float[]) this.R;
                    float f4 = z ? -fArr3[i8] : fArr3[i8];
                    int i9 = i6 + i7;
                    int i10 = i9 + i4;
                    float f5 = fArr[i10];
                    float f6 = fArr2[i10];
                    float f7 = (f5 * f3) - (f6 * f4);
                    float f8 = (f6 * f3) + (f5 * f4);
                    fArr[i10] = fArr[i9] - f7;
                    fArr2[i10] = fArr2[i9] - f8;
                    fArr[i9] = fArr[i9] + f7;
                    fArr2[i9] = fArr2[i9] + f8;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object P(C6586oU1 c6586oU1, C5273jb c5273jb, C4883i7 c4883i7, InterfaceC4174fU interfaceC4174fU) {
        C2633Zi c2633Zi;
        boolean z;
        C7398rW2 c7398rW2;
        C2529Yi c2529Yi;
        if (interfaceC4174fU instanceof C2633Zi) {
            c2633Zi = (C2633Zi) interfaceC4174fU;
            int i = c2633Zi.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2633Zi.W = i - Integer.MIN_VALUE;
            } else {
                c2633Zi = new C2633Zi(this, interfaceC4174fU);
            }
        } else {
            c2633Zi = new C2633Zi(this, interfaceC4174fU);
        }
        Object obj = c2633Zi.U;
        Object obj2 = XU.O;
        int i2 = c2633Zi.W;
        if (i2 == 0) {
            Gg3.i(obj);
            c5273jb.getClass();
            C2529Yi c2529Yi2 = new C2529Yi(c6586oU1);
            synchronized (((C8128uE0) this.R)) {
                try {
                    C2425Xi c2425Xi = (C2425Xi) ((C9369ys0) this.P).b(c2529Yi2);
                    if (c2425Xi == null) {
                        c2425Xi = (C2425Xi) ((C0525Fa2) this.Q).a(c2529Yi2);
                    }
                    if (c2425Xi != null) {
                        return c2425Xi.a;
                    }
                    c2633Zi.R = this;
                    c2633Zi.S = c2529Yi2;
                    z = false;
                    c2633Zi.T = false;
                    c2633Zi.W = 1;
                    Object objK = c4883i7.k(c2633Zi);
                    if (objK == obj2) {
                        return obj2;
                    }
                    c7398rW2 = this;
                    obj = objK;
                    c2529Yi = c2529Yi2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c2633Zi.T;
            c2529Yi = c2633Zi.S;
            c7398rW2 = c2633Zi.R;
            Gg3.i(obj);
        }
        synchronized (((C8128uE0) c7398rW2.R)) {
            try {
                if (obj == null) {
                    ((C0525Fa2) c7398rW2.Q).d(c2529Yi, new C2425Xi(null));
                } else if (z) {
                    ((C0525Fa2) c7398rW2.Q).d(c2529Yi, new C2425Xi(obj));
                } else {
                    ((C9369ys0) c7398rW2.P).e(c2529Yi, new C2425Xi(obj));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    public void Q(List list) {
        this.R = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ZW zw = (ZW) it.next();
                JSONObject jSONObject = new JSONObject();
                long j = zw.a;
                String str = zw.q;
                jSONObject.put("id", j);
                jSONObject.put("ts", zw.b);
                jSONObject.put("regime", zw.c);
                jSONObject.put("action", zw.d.name());
                jSONObject.put("pDirect", zw.e);
                jSONObject.put("alpha", zw.f);
                jSONObject.put("pFinal", zw.g);
                jSONObject.put("tau", zw.h);
                jSONObject.put("e", zw.i);
                jSONObject.put("owner", zw.j);
                jSONObject.put("name", zw.k);
                jSONObject.put("dur", zw.l);
                if (zw.m) {
                    jSONObject.put("hard", true);
                }
                if (zw.n) {
                    jSONObject.put("gist", true);
                }
                jSONObject.put("scorer", zw.o);
                jSONObject.put("reason", zw.p);
                if (str.length() > 0) {
                    jSONObject.put("snippet", str);
                }
                EnumC3910eV enumC3910eV = zw.r;
                if (enumC3910eV != null) {
                    jSONObject.put("fix", enumC3910eV.name());
                }
                jSONArray.put(jSONObject);
            }
            AbstractC3946ed0.q((File) this.P, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public void R(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.P = str;
    }

    public void S(InterfaceC3024bA interfaceC3024bA) {
        ((C4898iA) this.R).O.c = interfaceC3024bA;
    }

    public void T(GY gy) {
        ((C4898iA) this.R).O.a = gy;
    }

    public void U(C1091Km0 c1091Km0) {
        this.Q = c1091Km0;
    }

    public void V(EnumC8144uI0 enumC8144uI0) {
        ((C4898iA) this.R).O.b = enumC8144uI0;
    }

    public void W(long j) {
        ((C4898iA) this.R).O.d = j;
    }

    public void X(C0432Ed1 c0432Ed1) {
        if (AbstractC2894ag3.b(c0432Ed1.b, "multipart")) {
            this.Q = c0432Ed1;
        } else {
            throw new IllegalArgumentException(("multipart != " + c0432Ed1).toString());
        }
    }

    public void a(String str, String str2) {
        byte[] bytes = str2.getBytes(SD.a);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        ((ArrayList) this.R).add(AbstractC6756p63.a(str, null, new NT1(null, length, bytes, 0)));
    }

    @Override // defpackage.InterfaceC4343g60
    public /* bridge */ /* synthetic */ InterfaceC4343g60 b(Class cls, InterfaceC8554vp1 interfaceC8554vp1) {
        ((HashMap) this.P).put(cls, interfaceC8554vp1);
        ((HashMap) this.Q).remove(cls);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ba  */
    public void c(long j, List list, boolean z) {
        long[] jArr;
        boolean z2;
        long[] jArr2;
        boolean z3;
        int i;
        C9350yn1 c9350yn1;
        Object objE;
        Object obj;
        C0282Cs c0282Cs = (C0282Cs) this.Q;
        C2015Tj1 c2015Tj1 = (C2015Tj1) this.R;
        c2015Tj1.e = 0;
        long[] jArr3 = c2015Tj1.a;
        char c = 7;
        if (jArr3 != BY1.a) {
            AbstractC0450Ei.x(jArr3, -9187201950435737472L);
            long[] jArr4 = c2015Tj1.a;
            int i2 = c2015Tj1.d;
            int i3 = i2 >> 3;
            long j2 = 255 << ((i2 & 7) << 3);
            jArr4[i3] = ((~j2) & jArr4[i3]) | j2;
        }
        Arrays.fill(c2015Tj1.c, 0, c2015Tj1.d, (Object) null);
        c2015Tj1.f = BY1.c(c2015Tj1.d) - c2015Tj1.e;
        int size = list.size();
        boolean z4 = true;
        C0282Cs c0282Cs2 = c0282Cs;
        boolean z5 = true;
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) list.get(i4);
            if (z5) {
                C8266uk1 c8266uk1 = c0282Cs2.a;
                int i5 = c8266uk1.Q;
                if (i5 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = c8266uk1.O;
                int i6 = 0;
                while (true) {
                    obj = objArr[i6];
                    if (AbstractC2894ag3.b(((C9350yn1) obj).b, abstractC2902ai1)) {
                        break;
                    }
                    int i7 = i6 + 1;
                    if (i7 >= i5) {
                        obj = null;
                        break;
                    }
                    i6 = i7;
                }
                c9350yn1 = (C9350yn1) obj;
                if (c9350yn1 != null) {
                    c9350yn1.h = true;
                    c9350yn1.c.a(j);
                    Object objE2 = c2015Tj1.e(j);
                    if (objE2 == null) {
                        objE2 = new C2535Yj1();
                        int iC = c2015Tj1.c(j);
                        c2015Tj1.b[iC] = j;
                        c2015Tj1.c[iC] = objE2;
                    }
                    ((C2535Yj1) objE2).a(c9350yn1);
                } else {
                    z5 = false;
                    c9350yn1 = new C9350yn1(abstractC2902ai1);
                    c9350yn1.c.a(j);
                    objE = c2015Tj1.e(j);
                    if (objE == null) {
                        objE = new C2535Yj1();
                        int iC2 = c2015Tj1.c(j);
                        c2015Tj1.b[iC2] = j;
                        c2015Tj1.c[iC2] = objE;
                    }
                    ((C2535Yj1) objE).a(c9350yn1);
                    c0282Cs2.a.c(c9350yn1);
                }
            } else {
                c9350yn1 = new C9350yn1(abstractC2902ai1);
                c9350yn1.c.a(j);
                objE = c2015Tj1.e(j);
                if (objE == null) {
                    objE = new C2535Yj1();
                    int iC3 = c2015Tj1.c(j);
                    c2015Tj1.b[iC3] = j;
                    c2015Tj1.c[iC3] = objE;
                }
                ((C2535Yj1) objE).a(c9350yn1);
                c0282Cs2.a.c(c9350yn1);
            }
            c0282Cs2 = c9350yn1;
        }
        if (!z) {
            return;
        }
        long[] jArr5 = c2015Tj1.b;
        Object[] objArr2 = c2015Tj1.c;
        long[] jArr6 = c2015Tj1.a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j3 = jArr6[i8];
            if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8;
                int i10 = 8 - ((~(i8 - length)) >>> 31);
                int i11 = 0;
                while (i11 < i10) {
                    if ((j3 & 255) < 128) {
                        int i12 = (i8 << 3) + i11;
                        long j4 = jArr5[i12];
                        C2535Yj1 c2535Yj1 = (C2535Yj1) objArr2[i12];
                        C8266uk1 c8266uk2 = c0282Cs.a;
                        int i13 = c8266uk2.Q;
                        if (i13 > 0) {
                            Object[] objArr3 = c8266uk2.O;
                            int i14 = 0;
                            while (true) {
                                ((C9350yn1) objArr3[i14]).i(j4, c2535Yj1);
                                jArr2 = jArr5;
                                z3 = true;
                                int i15 = i14 + 1;
                                if (i15 >= i13) {
                                    break;
                                }
                                i14 = i15;
                                jArr5 = jArr2;
                            }
                        } else {
                            jArr2 = jArr5;
                            z3 = true;
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr5;
                        z3 = z4;
                        i = i9;
                    }
                    j3 >>= i;
                    i11++;
                    z4 = z3;
                    i9 = i;
                    jArr5 = jArr2;
                }
                jArr = jArr5;
                z2 = z4;
                if (i10 != i9) {
                    return;
                }
            } else {
                jArr = jArr5;
                z2 = z4;
            }
            if (i8 == length) {
                return;
            }
            i8++;
            z4 = z2;
            jArr5 = jArr;
            c = 7;
        }
    }

    public C2645Zl d() {
        String strJ = ((C1194Lm) this.P) == null ? " videoSpec" : "";
        if (((C7464rl) this.Q) == null) {
            strJ = strJ.concat(" audioSpec");
        }
        if (((Integer) this.R) == null) {
            strJ = AbstractC3708dj.j(strJ, " outputFormat");
        }
        if (strJ.isEmpty()) {
            return new C2645Zl((C1194Lm) this.P, (C7464rl) this.Q, ((Integer) this.R).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    public C0674Gm e() {
        String strConcat = ((String) this.P) == null ? " backendName" : "";
        if (((EnumC3337cL1) this.R) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new C0674Gm((String) this.P, (byte[]) this.Q, (EnumC3337cL1) this.R);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    public C9602zj1 f() {
        ArrayList arrayList = (ArrayList) this.R;
        if (!arrayList.isEmpty()) {
            return new C9602zj1((C1849Ru) this.P, (C0432Ed1) this.Q, AbstractC5471kJ2.x(arrayList));
        }
        throw new IllegalStateException("Multipart body must have at least one part.".toString());
    }

    @Override // defpackage.InterfaceC9385yw0
    public void g(C0195Bw0 c0195Bw0) {
        ((InterfaceC2077Tz) this.P).l(new C1761Qy(AbstractC1329Mu.h("Photo capture fail: ", c0195Bw0.getMessage()), null, false));
    }

    public ArrayList h() {
        ArrayList arrayList;
        synchronized (this.Q) {
            List listH = H();
            arrayList = new ArrayList();
            for (Object obj : listH) {
                if (((ZW) obj).r != null) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public void i(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.Q;
        C9323yh0 c9323yh0A = c6688or2.a();
        if (str == null) {
            c9323yh0A.A(1);
        } else {
            c9323yh0A.q(1, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    @Override // defpackage.InterfaceC8896x60
    public InterfaceC9164y60 j(int i) {
        switch (this.O) {
            case 2:
                return A(i);
            default:
                return B(i);
        }
    }

    public void l(Bundle bundle) {
        HashSet hashSet;
        String string = ((Context) this.R).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = (HashSet) this.Q;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (EA0.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    p((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new C6288nN(e);
            }
        }
    }

    public boolean m(C7416rb c7416rb, boolean z) {
        boolean z2;
        boolean z3;
        C0282Cs c0282Cs = (C0282Cs) this.Q;
        if (!c0282Cs.a((C9252yR0) c7416rb.Q, (InterfaceC7876tI0) this.P, c7416rb, z)) {
            return false;
        }
        C8266uk1 c8266uk1 = c0282Cs.a;
        int i = c8266uk1.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1.O;
            int i2 = 0;
            z2 = false;
            do {
                z2 = ((C9350yn1) objArr[i2]).h(c7416rb, z) || z2;
                i2++;
            } while (i2 < i);
        } else {
            z2 = false;
        }
        int i3 = c8266uk1.Q;
        if (i3 > 0) {
            Object[] objArr2 = c8266uk1.O;
            int i4 = 0;
            z3 = false;
            do {
                z3 = ((C9350yn1) objArr2[i4]).g(c7416rb) || z3;
                i4++;
            } while (i4 < i3);
        } else {
            z3 = false;
        }
        c0282Cs.c(c7416rb);
        return z3 || z2;
    }

    @Override // defpackage.InterfaceC9385yw0
    public void n(C6666om0 c6666om0) {
        ((C5109iz) this.Q).getClass();
        String strConcat = C5109iz.d((String) this.R).concat(" camera se photo le li aur gallery (Pictures/Maya) me save kar di 📸");
        Uri uri = (Uri) c6666om0.P;
        ((InterfaceC2077Tz) this.P).l(new C1761Qy(strConcat, uri != null ? uri.toString() : null, true));
    }

    @Override // defpackage.InterfaceC8896x60
    public boolean o(int i) {
        switch (this.O) {
            case 2:
                return ((InterfaceC8896x60) this.P).o(i) && A(i) != null;
            default:
                return ((InterfaceC8896x60) this.P).o(i) && B(i) != null;
        }
    }

    public Object p(Class cls, HashSet hashSet) {
        Object objB;
        if (Sb3.b()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = (HashMap) this.P;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                EA0 ea0 = (EA0) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = ea0.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            p(cls2, hashSet);
                        }
                    }
                }
                objB = ea0.b((Context) this.R);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new C6288nN(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public String q(boolean z) {
        StringBuilder sb = (StringBuilder) this.P;
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(string.length());
        int length = string.length();
        int iA = 0;
        while (iA < string.length()) {
            char cCharAt = string.charAt(iA);
            if (cCharAt == '[') {
                Ea3 ea3E = AbstractC2018Tk0.e(string, iA, z);
                boolean z2 = ea3E instanceof C1706Qk0;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.Q;
                if (z2) {
                    C1706Qk0 c1706Qk0 = (C1706Qk0) ea3E;
                    linkedHashSet.add(c1706Qk0.b);
                    iA = AbstractC2018Tk0.a(string, c1706Qk0.a, sb2, (Character) this.R);
                } else {
                    if (ea3E.equals(C1810Rk0.b)) {
                        length = iA;
                        break;
                    }
                    if (ea3E instanceof C1602Pk0) {
                        String str = ((C1602Pk0) ea3E).a;
                        if (str.length() > 0) {
                            linkedHashSet.add(str);
                        }
                        length = string.length();
                        break;
                    }
                    ea3E.equals(C1810Rk0.a);
                }
            }
            sb2.append(cCharAt);
            iA++;
        }
        sb.setLength(0);
        if (length < string.length()) {
            sb.append((CharSequence) string, length, string.length());
        }
        if (sb2.length() > 0) {
            this.R = Character.valueOf(AbstractC5868ln2.N(sb2));
        }
        return sb2.toString();
    }

    public void r() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        c3229bx.a(new RunnableC5804la(this, 6), AbstractC3162bg3.b());
        ((RunnableScheduledFutureC7749sp0) this.R).O.set(c3229bx);
        return "HandlerScheduledFuture-" + ((Callable) this.Q).toString();
    }

    public InterfaceC3024bA t() {
        return ((C4898iA) this.R).O.c;
    }

    public String toString() {
        switch (this.O) {
            case 20:
                StringBuilder sb = new StringBuilder(128);
                sb.append("FragmentManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C9516zQ0 u() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((C8128uE0) this.R)) {
            try {
                C9516zQ0 c9516zQ0 = (C9516zQ0) this.Q;
                if (c9516zQ0 != null && localeList == ((LocaleList) this.P)) {
                    return c9516zQ0;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new C9248yQ0(localeList.get(i)));
                }
                C9516zQ0 c9516zQ1 = new C9516zQ0(arrayList);
                this.P = localeList;
                this.Q = c9516zQ1;
                return c9516zQ1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public GY v() {
        return ((C4898iA) this.R).O.a;
    }

    public C6644oh0 w() {
        return (C6644oh0) this.R;
    }

    public C1091Km0 x() {
        return (C1091Km0) this.Q;
    }

    public EnumC8144uI0 z() {
        return ((C4898iA) this.R).O.b;
    }

    public /* synthetic */ C7398rW2(int i, boolean z) {
        this.O = i;
    }

    public C7398rW2(int i) {
        this.O = i;
        switch (i) {
            case 7:
                this.R = new C8128uE0();
                return;
            case 8:
                this.P = new C9369ys0(16);
                C0525Fa2 c0525Fa2 = new C0525Fa2();
                c0525Fa2.a = AbstractC5386k03.a;
                c0525Fa2.b = AbstractC5386k03.b;
                c0525Fa2.c = 0;
                this.Q = c0525Fa2;
                this.R = new C8128uE0();
                return;
            case TYPE_SFIXED32_VALUE:
                float[] fArr = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                for (int i2 = 0; i2 < 256; i2++) {
                    fArr[i2] = (float) Math.cos((((double) i2) * (-6.283185307179586d)) / ((double) 512));
                }
                this.Q = fArr;
                float[] fArr2 = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                for (int i3 = 0; i3 < 256; i3++) {
                    fArr2[i3] = (float) Math.sin((((double) i3) * (-6.283185307179586d)) / ((double) 512));
                }
                this.R = fArr2;
                if (Integer.bitCount(512) == 1) {
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(512);
                    int[] iArr = new int[512];
                    for (int i4 = 0; i4 < 512; i4++) {
                        iArr[i4] = Integer.reverse(i4) >>> (32 - iNumberOfTrailingZeros);
                    }
                    this.P = iArr;
                    return;
                }
                throw new IllegalArgumentException("FFT size must be a power of two".toString());
            case 20:
                this.P = new ArrayList();
                new H53();
                new C5537ka0(this, 1);
                this.Q = new AtomicInteger();
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                new C1799Rh1(this);
                new CopyOnWriteArrayList();
                this.R = new C6644oh0();
                new ArrayDeque();
                new RunnableC5804la(this, 4);
                return;
            case 22:
                this.P = new StringBuilder();
                this.Q = new LinkedHashSet();
                return;
            case 29:
                String string = UUID.randomUUID().toString();
                C1849Ru c1849Ru = new C1849Ru(string.getBytes(SD.a));
                c1849Ru.Q = string;
                this.P = c1849Ru;
                this.Q = C9602zj1.e;
                this.R = new ArrayList();
                return;
            default:
                this.P = new HashMap();
                this.Q = new HashMap();
                this.R = Z;
                return;
        }
    }

    public C7398rW2(String str, ArrayList arrayList) {
        this.O = 17;
        this.P = str;
        this.Q = arrayList.isEmpty() ? AbstractC9487zJ.a : arrayList;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(20L, timeUnit);
        this.R = AbstractC0094Ax.c(c4005eq1, 90L, timeUnit, c4005eq1);
    }

    public C7398rW2(WorkDatabase workDatabase) {
        this.O = 0;
        this.P = workDatabase;
        new MY(workDatabase, 4);
        this.Q = new C6688or2(workDatabase, 2);
        this.R = new C6688or2(workDatabase, 3);
    }

    public C7398rW2(InterfaceC7876tI0 interfaceC7876tI0) {
        this.O = 25;
        this.P = interfaceC7876tI0;
        this.Q = new C0282Cs(1);
        this.R = new C2015Tj1(10);
    }

    public C7398rW2(InterfaceC8896x60 interfaceC8896x60, W30 w30) {
        this.O = 18;
        this.R = new HashMap();
        this.P = interfaceC8896x60;
        this.Q = w30;
    }

    public C7398rW2(Context context, C2659Zo1 c2659Zo1, ExecutorService executorService) {
        this.O = 16;
        this.P = executorService;
        this.Q = context;
        this.R = c2659Zo1;
    }

    public C7398rW2(C3816e8 c3816e8) {
        this.O = 6;
        String strB = c3816e8.b("resultCut");
        String strB2 = c3816e8.b("resultStub");
        String strB3 = c3816e8.b("photoGone");
        this.P = strB;
        this.Q = strB2;
        this.R = strB3;
    }

    public C7398rW2(View view) {
        this.O = 26;
        this.P = view;
        this.Q = AbstractC3969eh3.a(new QA0(this, 0));
        this.R = new C1563Pa1(view);
    }

    public C7398rW2(C4898iA c4898iA) {
        this.O = 13;
        this.R = c4898iA;
        this.P = new LW1(this, 13);
    }

    public C7398rW2(Context context, int i) {
        this.O = i;
        switch (i) {
            case 3:
                File file = new File(context.getFilesDir(), "msa");
                file.mkdirs();
                this.P = new File(file, "decisions.json");
                this.Q = new Object();
                break;
            case 4:
                File file2 = new File(context.getFilesDir(), "wiki");
                this.P = file2;
                this.Q = new File(file2, "index.json");
                this.R = new Object();
                break;
            case 27:
                this.P = context;
                this.Q = (WindowManager) context.getSystemService("window");
                break;
            case 28:
                this.P = context;
                this.Q = (WindowManager) context.getSystemService("window");
                break;
            default:
                this.R = context.getApplicationContext();
                this.Q = new HashSet();
                this.P = new HashMap();
                break;
        }
    }

    public C7398rW2(InterfaceC8896x60 interfaceC8896x60) {
        this.O = 2;
        C8548vo c8548vo = U;
        this.R = new HashMap();
        this.P = interfaceC8896x60;
        this.Q = c8548vo;
    }

    public C7398rW2(C6956pr2 c6956pr2, C0675Gm0 c0675Gm0, InterfaceC5944m50 interfaceC5944m50, Set set) {
        this.O = 19;
        this.P = c0675Gm0;
        this.Q = c6956pr2;
        this.R = interfaceC5944m50;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            I(str, 0, str.length(), 1, true, new C50(str));
        }
    }

    public C7398rW2(RunnableScheduledFutureC7749sp0 runnableScheduledFutureC7749sp0, Handler handler, Callable callable) {
        this.O = 23;
        this.R = runnableScheduledFutureC7749sp0;
        this.P = handler;
        this.Q = callable;
    }

    public C7398rW2(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = 24;
        C0683Go0 c0683Go0 = C0683Go0.d0;
        int i = AbstractC8547vn2.a;
        this.P = interfaceC0035Ai0;
        this.Q = c0683Go0;
        this.R = new C7191qj1(29);
    }
}
