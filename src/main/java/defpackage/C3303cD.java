package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: cD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3303cD implements VE2 {
    public final LS1 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final KI2 e;
    public final KI2 f;
    public final int g;

    public C3303cD(Context context, KI2 ki2, KI2 ki3) {
        AE0 ae0 = new AE0();
        C0675Gm0.R.x(ae0);
        ae0.R = true;
        this.a = new LS1(ae0);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(C1953Su.c);
        this.e = ki3;
        this.f = ki2;
        this.g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(AbstractC1329Mu.h("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x0108  */
    public final C1086Kl a(C1086Kl c1086Kl) {
        int type;
        int subtype;
        Map map;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        C4561gv1 c4561gv1C = c1086Kl.c();
        int i = Build.VERSION.SDK_INT;
        Map map2 = (Map) c4561gv1C.f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i));
        c4561gv1C.c("model", Build.MODEL);
        c4561gv1C.c("hardware", Build.HARDWARE);
        c4561gv1C.c("device", Build.DEVICE);
        c4561gv1C.c("product", Build.PRODUCT);
        c4561gv1C.c("os-uild", Build.ID);
        c4561gv1C.c("manufacturer", Build.MANUFACTURER);
        c4561gv1C.c("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        Map map3 = (Map) c4561gv1C.f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = EnumC4529gn1.O;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        Map map4 = (Map) c4561gv1C.f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = EnumC4261fn1.O;
                subtype = 100;
            } else if (((EnumC4261fn1) EnumC4261fn1.O.get(subtype)) == null) {
            }
            map = (Map) c4561gv1C.f;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            c4561gv1C.c("country", Locale.getDefault().getCountry());
            c4561gv1C.c("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            c4561gv1C.c("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                AbstractC5312ji3.s("CctTransportBackend");
            }
            c4561gv1C.c("application_build", Integer.toString(i2));
            return c4561gv1C.f();
        }
        SparseArray sparseArray3 = EnumC4261fn1.O;
        subtype = 0;
        map = (Map) c4561gv1C.f;
        if (map != null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        c4561gv1C.c("country", Locale.getDefault().getCountry());
        c4561gv1C.c("locale", Locale.getDefault().getLanguage());
        Context context2 = this.c;
        c4561gv1C.c("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        c4561gv1C.c("application_build", Integer.toString(i2));
        return c4561gv1C.f();
    }
}
