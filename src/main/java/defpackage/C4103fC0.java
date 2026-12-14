package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Debug;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: fC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4103fC0 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static final C3208br2 b = new C3208br2(C0683Go0.m0);
    public static volatile boolean c;
    public static volatile String d;
    public static volatile long e;

    public static long a(Context context) {
        long j = e;
        if (j != 0) {
            return j;
        }
        byte[] bArr = (byte[]) AbstractC6552oM.K(e(context));
        if (bArr == null) {
            return 0L;
        }
        long j2 = 0;
        for (byte b2 : c(bArr)) {
            j2 = ((j2 >>> 56) ^ (j2 << 8)) ^ (((long) b2) & 255);
        }
        if (j2 == 0) {
            j2 = 1;
        }
        e = j2;
        return j2;
    }

    public static void b(Context context) {
        try {
            if ((context.getApplicationInfo().flags & 2) != 0) {
                c = true;
            }
        } catch (Throwable unused) {
        }
        try {
            if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
                c = true;
            }
        } catch (Throwable unused2) {
        }
        try {
            try {
                Class.forName("de.robv.android.xposed.XposedBridge");
            } catch (Throwable unused3) {
                File file = new File("/proc/self/maps");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), SD.a), 8192);
                try {
                    Iterator it = new C2828aS(new C0554Fi(bufferedReader, 2)).iterator();
                    while (it.hasNext()) {
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        if (AbstractC5868ln2.x(lowerCase, "frida", false) || AbstractC5868ln2.x(lowerCase, "xposed", false) || AbstractC5868ln2.x(lowerCase, "substrate", false) || AbstractC5868ln2.x(lowerCase, "gum-js-loop", false)) {
                            AbstractC8254uh3.a(bufferedReader, null);
                        }
                    }
                    AbstractC8254uh3.a(bufferedReader, null);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            c = true;
        } catch (Throwable unused4) {
        }
    }

    public static byte[] c(byte[] bArr) {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }

    public static String d(Context context) {
        String str = d;
        if (str != null) {
            return str;
        }
        byte[] bArr = (byte[]) AbstractC6552oM.K(e(context));
        String strF = bArr != null ? f(c(bArr)) : null;
        if (strF != null) {
            d = strF;
        }
        return strF;
    }

    public static List e(Context context) {
        ArrayList arrayList;
        Q50 q50 = Q50.O;
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            int i = 0;
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(packageName, 134217728).signingInfo;
                if (signingInfo == null) {
                    return q50;
                }
                if (signingInfo.hasMultipleSigners()) {
                    Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                    arrayList = new ArrayList(apkContentsSigners.length);
                    int length = apkContentsSigners.length;
                    while (i < length) {
                        arrayList.add(apkContentsSigners[i].toByteArray());
                        i++;
                    }
                } else {
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    arrayList = new ArrayList(signingCertificateHistory.length);
                    int length2 = signingCertificateHistory.length;
                    while (i < length2) {
                        arrayList.add(signingCertificateHistory[i].toByteArray());
                        i++;
                    }
                }
            } else {
                Signature[] signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
                if (signatureArr == null) {
                    return q50;
                }
                arrayList = new ArrayList(signatureArr.length);
                int length3 = signatureArr.length;
                while (i < length3) {
                    arrayList.add(signatureArr[i].toByteArray());
                    i++;
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return q50;
        }
    }

    public static String f(byte[] bArr) {
        return AbstractC0450Ei.D(bArr, "", null, null, C0283Cs0.d0, 30);
    }
}
