package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: g53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4341g53 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static C6986pz0 b;

    public static boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            C1678Qd0.b();
            C1678Qd0 c1678Qd0B = C1678Qd0.b();
            c1678Qd0B.a();
            Context context = c1678Qd0B.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0186 A[Catch: NumberFormatException -> 0x017a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {NumberFormatException -> 0x017a, blocks: (B:97:0x016c, B:105:0x0186), top: B:132:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0190  */
    /* JADX WARN: Code duplicated, block: B:125:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[PHI: r5
  0x00ca: PHI (r5v22 java.lang.String) = (r5v21 java.lang.String), (r5v33 java.lang.String) binds: [B:43:0x00b2, B:47:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x0113  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d  */
    /* JADX WARN: Code duplicated, block: B:78:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code duplicated, block: B:82:0x012b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0135  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:91:0x014d  */
    /* JADX WARN: Code duplicated, block: B:95:0x015f  */
    /* JADX WARN: Code duplicated, block: B:97:0x016c A[Catch: NumberFormatException -> 0x017a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {NumberFormatException -> 0x017a, blocks: (B:97:0x016c, B:105:0x0186), top: B:132:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0171  */
    public static void b(Intent intent) {
        WE2 we2;
        int iIntValue;
        int i;
        String string;
        EnumC1791Rf1 enumC1791Rf1;
        String string2;
        byte b2;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        String str5;
        long j;
        long j2;
        C1678Qd0 c1678Qd0B;
        C3149be0 c3149be0;
        String str6;
        String str7;
        String[] strArrSplit;
        String str8;
        if (e(intent)) {
            c("_nr", intent.getExtras());
        }
        int i2 = 0;
        if (!((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : a()) || (we2 = (WE2) FirebaseMessaging.l.get()) == null) {
            return;
        }
        C1999Tf1 c1999Tf1 = null;
        str = null;
        String str9 = null;
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = Bundle.EMPTY;
            }
            Object obj = extras.get("google.ttl");
            if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
            } else {
                if (obj instanceof String) {
                    try {
                        iIntValue = Integer.parseInt((String) obj);
                    } catch (NumberFormatException unused) {
                        Objects.toString(obj);
                        i = 0;
                    }
                }
                i = 0;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    try {
                        C1678Qd0 c1678Qd0B2 = C1678Qd0.b();
                        Object obj2 = C2094Ud0.m;
                        c1678Qd0B2.a();
                        string = (String) W83.d(((C2094Ud0) c1678Qd0B2.d.b(InterfaceC2198Vd0.class)).c());
                    } catch (InterruptedException | ExecutionException e) {
                        throw new RuntimeException(e);
                    }
                }
                String str10 = string;
                C1678Qd0 c1678Qd0B3 = C1678Qd0.b();
                c1678Qd0B3.a();
                String packageName = c1678Qd0B3.a.getPackageName();
                if (C2659Zo1.r(extras)) {
                    enumC1791Rf1 = EnumC1791Rf1.DISPLAY_NOTIFICATION;
                } else {
                    enumC1791Rf1 = EnumC1791Rf1.DATA_MESSAGE;
                }
                EnumC1791Rf1 enumC1791Rf2 = enumC1791Rf1;
                string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        b2 = 1;
                    } else if ("normal".equals(string2)) {
                        b2 = 2;
                    } else {
                        b2 = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    b2 = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        b2 = 1;
                    } else if ("normal".equals(string2)) {
                        b2 = 2;
                    } else {
                        b2 = 0;
                    }
                }
                if (b2 == 2) {
                    i2 = 5;
                } else if (b2 == 1) {
                    i2 = 10;
                }
                int i3 = i2;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    str = string3;
                } else {
                    str = "";
                }
                string4 = extras.getString("from");
                if (string4 != null && string4.startsWith("/topics/")) {
                    str9 = string4;
                }
                if (str9 != null) {
                    str2 = str9;
                } else {
                    str2 = "";
                }
                string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    str3 = string5;
                } else {
                    str3 = "";
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    str4 = string6;
                } else {
                    str4 = "";
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    str5 = string7;
                } else {
                    str5 = "";
                }
                if (extras.containsKey("google.c.sender.id")) {
                    try {
                        j = Long.parseLong(extras.getString("google.c.sender.id"));
                    } catch (NumberFormatException unused2) {
                        c1678Qd0B = C1678Qd0.b();
                        c1678Qd0B.a();
                        c3149be0 = c1678Qd0B.c;
                        str6 = c3149be0.e;
                        if (str6 != null) {
                            try {
                                j = Long.parseLong(str6);
                            } catch (NumberFormatException unused3) {
                                c1678Qd0B.a();
                                str7 = c3149be0.b;
                                try {
                                    if (str7.startsWith("1:")) {
                                        strArrSplit = str7.split(":");
                                        if (strArrSplit.length >= 2) {
                                            str8 = strArrSplit[1];
                                            if (str8.isEmpty()) {
                                                j = Long.parseLong(str8);
                                            }
                                        }
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(str7);
                                    }
                                } catch (NumberFormatException unused4) {
                                }
                            }
                        } else {
                            c1678Qd0B.a();
                            str7 = c3149be0.b;
                            if (str7.startsWith("1:")) {
                                j = Long.parseLong(str7);
                            } else {
                                strArrSplit = str7.split(":");
                                if (strArrSplit.length >= 2) {
                                    str8 = strArrSplit[1];
                                    if (str8.isEmpty()) {
                                        j = Long.parseLong(str8);
                                    }
                                }
                                j = 0;
                            }
                        }
                    }
                } else {
                    c1678Qd0B = C1678Qd0.b();
                    c1678Qd0B.a();
                    c3149be0 = c1678Qd0B.c;
                    str6 = c3149be0.e;
                    if (str6 != null) {
                        j = Long.parseLong(str6);
                    } else {
                        c1678Qd0B.a();
                        str7 = c3149be0.b;
                        if (str7.startsWith("1:")) {
                            j = Long.parseLong(str7);
                        } else {
                            strArrSplit = str7.split(":");
                            if (strArrSplit.length >= 2) {
                                str8 = strArrSplit[1];
                                if (str8.isEmpty()) {
                                    j = Long.parseLong(str8);
                                }
                            }
                            j = 0;
                        }
                    }
                }
                if (j > 0) {
                    j2 = j;
                } else {
                    j2 = 0;
                }
                c1999Tf1 = new C1999Tf1(j2, str, str10, enumC1791Rf2, packageName, str3, i3, i, str2, str4, str5);
            }
            i = iIntValue;
            string = extras.getString("google.to");
            if (TextUtils.isEmpty(string)) {
                C1678Qd0 c1678Qd0B4 = C1678Qd0.b();
                Object obj3 = C2094Ud0.m;
                c1678Qd0B4.a();
                string = (String) W83.d(((C2094Ud0) c1678Qd0B4.d.b(InterfaceC2198Vd0.class)).c());
            }
            String str11 = string;
            C1678Qd0 c1678Qd0B5 = C1678Qd0.b();
            c1678Qd0B5.a();
            String packageName2 = c1678Qd0B5.a.getPackageName();
            if (C2659Zo1.r(extras)) {
                enumC1791Rf1 = EnumC1791Rf1.DISPLAY_NOTIFICATION;
            } else {
                enumC1791Rf1 = EnumC1791Rf1.DATA_MESSAGE;
            }
            EnumC1791Rf1 enumC1791Rf3 = enumC1791Rf1;
            string2 = extras.getString("google.delivered_priority");
            if (string2 != null) {
                if ("high".equals(string2)) {
                    b2 = 1;
                } else if ("normal".equals(string2)) {
                    b2 = 2;
                } else {
                    b2 = 0;
                }
            } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                b2 = 2;
            } else {
                string2 = extras.getString("google.priority");
                if ("high".equals(string2)) {
                    b2 = 1;
                } else if ("normal".equals(string2)) {
                    b2 = 2;
                } else {
                    b2 = 0;
                }
            }
            if (b2 == 2) {
                i2 = 5;
            } else if (b2 == 1) {
                i2 = 10;
            }
            int i4 = i2;
            string3 = extras.getString("google.message_id");
            if (string3 == null) {
                string3 = extras.getString("message_id");
            }
            if (string3 != null) {
                str = string3;
            } else {
                str = "";
            }
            string4 = extras.getString("from");
            if (string4 != null) {
                str9 = string4;
            }
            if (str9 != null) {
                str2 = str9;
            } else {
                str2 = "";
            }
            string5 = extras.getString("collapse_key");
            if (string5 != null) {
                str3 = string5;
            } else {
                str3 = "";
            }
            string6 = extras.getString("google.c.a.m_l");
            if (string6 != null) {
                str4 = string6;
            } else {
                str4 = "";
            }
            string7 = extras.getString("google.c.a.c_l");
            if (string7 != null) {
                str5 = string7;
            } else {
                str5 = "";
            }
            if (extras.containsKey("google.c.sender.id")) {
                j = Long.parseLong(extras.getString("google.c.sender.id"));
            } else {
                c1678Qd0B = C1678Qd0.b();
                c1678Qd0B.a();
                c3149be0 = c1678Qd0B.c;
                str6 = c3149be0.e;
                if (str6 != null) {
                    j = Long.parseLong(str6);
                } else {
                    c1678Qd0B.a();
                    str7 = c3149be0.b;
                    if (str7.startsWith("1:")) {
                        j = Long.parseLong(str7);
                    } else {
                        strArrSplit = str7.split(":");
                        if (strArrSplit.length >= 2) {
                            str8 = strArrSplit[1];
                            if (str8.isEmpty()) {
                                j = Long.parseLong(str8);
                            }
                        }
                        j = 0;
                    }
                }
            }
            if (j > 0) {
                j2 = j;
            } else {
                j2 = 0;
            }
            c1999Tf1 = new C1999Tf1(j2, str, str11, enumC1791Rf3, packageName2, str3, i4, i, str2, str4, str5);
        }
        if (c1999Tf1 == null) {
            return;
        }
        try {
            ((XE2) we2).a("FCM_CLIENT_EVENT_LOGGING", new B60("proto"), new C5407k5(21)).a(new C0982Jl(new C2103Uf1(c1999Tf1), EnumC3337cL1.O, new C5593km(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException unused5) {
        }
    }

    public static void c(String str, Bundle bundle) {
        try {
            C1678Qd0.b();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException unused) {
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException unused2) {
                }
            }
            String str2 = C2659Zo1.r(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            C1678Qd0 c1678Qd0B = C1678Qd0.b();
            c1678Qd0B.a();
            AbstractC9355yo2.m(c1678Qd0B.d.b(InterfaceC5427k9.class));
        } catch (IllegalStateException unused3) {
        }
    }

    public static C1085Kk2 d(List list, List list2, long j, float f, float f2, float f3, float f4) {
        int[] iArr = new int[3];
        for (int i = 0; i < 3; i++) {
            iArr[i] = Qh3.n(((C8427vM) list.get(i)).a);
        }
        int[] iArr2 = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            iArr2[i2] = Qh3.n(((C8427vM) list2.get(i2)).a);
        }
        return new C1085Kk2(iArr, iArr2, Qh3.n(j), f, f2, f3, f4);
    }

    public static boolean e(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }
}
