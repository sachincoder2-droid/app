package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Process;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Log;
import com.getmaya.android.agentic.ondevice.PocketTtsNative;
import com.getmaya.android.tapsend.TapSendActivity;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

/* JADX INFO: renamed from: d83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3553d83 {
    public static C6986pz0 a;
    public static volatile InterfaceC4013es1 b;

    /* JADX WARN: Type inference failed for: r3v5, types: [Dd0] */
    public static void a(Context context, String str, String str2, String str3, final InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object c0743Hd0;
        Object nu1;
        C0535Fd0 c0535Fd0 = C0535Fd0.a;
        int i = Build.VERSION.SDK_INT;
        EnumC0847Id0 enumC0847Id0 = EnumC0847Id0.S;
        if (i < 28) {
            interfaceC0139Bi0.k(enumC0847Id0);
            return;
        }
        C0639Gd0 c0639Gd0 = C0639Gd0.a;
        try {
            SecretKey secretKeyG = g();
            if (secretKeyG == null) {
                c0743Hd0 = c0639Gd0;
            } else {
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(secretKeyG);
                c0743Hd0 = new C0743Hd0(mac);
            }
        } catch (KeyPermanentlyInvalidatedException unused) {
            c0743Hd0 = c0535Fd0;
        } catch (Exception unused2) {
        }
        if (!(c0743Hd0 instanceof C0743Hd0)) {
            if (c0743Hd0.equals(c0535Fd0)) {
                interfaceC0139Bi0.k(EnumC0847Id0.R);
                return;
            } else {
                if (!c0743Hd0.equals(c0639Gd0)) {
                    throw new C6288nN();
                }
                interfaceC0139Bi0.k(enumC0847Id0);
                return;
            }
        }
        Mac mac2 = ((C0743Hd0) c0743Hd0).a;
        final C4696hQ1 c4696hQ1 = new C4696hQ1();
        try {
            R0.s();
            BiometricPrompt.Builder negativeButton = R0.g(context).setTitle(str).setSubtitle(str2).setNegativeButton(str3, context.getMainExecutor(), new DialogInterface.OnClickListener() { // from class: Dd0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    AbstractC3553d83.b(c4696hQ1, interfaceC0139Bi0, EnumC0847Id0.P);
                }
            });
            if (Build.VERSION.SDK_INT >= 30) {
                negativeButton.setAllowedAuthenticators(15);
            }
            BiometricPrompt biometricPromptBuild = negativeButton.build();
            R0.C();
            biometricPromptBuild.authenticate(R0.k(mac2), new CancellationSignal(), context.getMainExecutor(), new C0951Jd0(c4696hQ1, interfaceC0139Bi0));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            b(c4696hQ1, interfaceC0139Bi0, enumC0847Id0);
        }
    }

    public static final void b(C4696hQ1 c4696hQ1, InterfaceC0139Bi0 interfaceC0139Bi0, EnumC0847Id0 enumC0847Id0) {
        if (c4696hQ1.O) {
            return;
        }
        c4696hQ1.O = true;
        interfaceC0139Bi0.k(enumC0847Id0);
    }

    public static EnumC0431Ed0 c(Context context) {
        Object nu1;
        int i = Build.VERSION.SDK_INT;
        EnumC0431Ed0 enumC0431Ed0 = EnumC0431Ed0.Q;
        if (i < 28) {
            return enumC0431Ed0;
        }
        EnumC0431Ed0 enumC0431Ed1 = EnumC0431Ed0.O;
        EnumC0431Ed0 enumC0431Ed2 = EnumC0431Ed0.P;
        if (i >= 30) {
            BiometricManager biometricManagerE = AbstractC3257c30.e(context.getSystemService(AbstractC3257c30.f()));
            if (biometricManagerE == null) {
                return enumC0431Ed0;
            }
            int iCanAuthenticate = biometricManagerE.canAuthenticate(15);
            if (iCanAuthenticate != 0) {
                return iCanAuthenticate != 11 ? enumC0431Ed0 : enumC0431Ed2;
            }
            return enumC0431Ed1;
        }
        if (i >= 29) {
            BiometricManager biometricManagerE2 = AbstractC3257c30.e(context.getSystemService(AbstractC3257c30.f()));
            if (biometricManagerE2 == null) {
                return enumC0431Ed0;
            }
            int iCanAuthenticate2 = biometricManagerE2.canAuthenticate();
            if (iCanAuthenticate2 != 0) {
                return iCanAuthenticate2 != 11 ? enumC0431Ed0 : enumC0431Ed2;
            }
            return enumC0431Ed1;
        }
        try {
            FingerprintManager fingerprintManager = (FingerprintManager) context.getSystemService(FingerprintManager.class);
            if (fingerprintManager == null || !fingerprintManager.isHardwareDetected()) {
                nu1 = enumC0431Ed0;
            } else {
                nu1 = enumC0431Ed1;
                if (!fingerprintManager.hasEnrolledFingerprints()) {
                    nu1 = enumC0431Ed2;
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = enumC0431Ed0;
        if (!(nu1 instanceof NU1)) {
            obj = nu1;
        }
        return (EnumC0431Ed0) obj;
    }

    public static InterfaceC4013es1 d(Context context) {
        InterfaceC4013es1 c3478cs1;
        InterfaceC4013es1 interfaceC4013es1 = b;
        if (interfaceC4013es1 != null) {
            return interfaceC4013es1;
        }
        boolean zF = f();
        boolean zI = i(context);
        if (!zF) {
            c3478cs1 = new C3478cs1(1, "this process is not arm64-v8a");
        } else if (zI) {
            c3478cs1 = new C3478cs1(2, "low-memory phone");
        } else {
            String strLoad = PocketTtsNative.INSTANCE.load();
            c3478cs1 = strLoad == null ? C3745ds1.a : new C3478cs1(3, strLoad);
        }
        b = c3478cs1;
        return c3478cs1;
    }

    public static boolean e() {
        Object nu1;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("maya_applock_finger_v1");
        } catch (Throwable unused) {
        }
        try {
            KeyGenParameterSpec.Builder invalidatedByBiometricEnrollment = new KeyGenParameterSpec.Builder("maya_applock_finger_v1", 4).setUserAuthenticationRequired(true).setInvalidatedByBiometricEnrollment(true);
            if (Build.VERSION.SDK_INT >= 30) {
                invalidatedByBiometricEnrollment.setUserAuthenticationParameters(0, 2);
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
            keyGenerator.init(invalidatedByBiometricEnrollment.build());
            keyGenerator.generateKey();
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC1258Mc0.m("APPLOCK finger key failed ", thA);
        }
        Boolean bool = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = bool;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    public static boolean f() {
        Object nu1;
        boolean z;
        String[] strArr;
        try {
            if (!Process.is64Bit() || (strArr = Build.SUPPORTED_64_BIT_ABIS) == null) {
                z = false;
            } else {
                z = true;
                if (!AbstractC0450Ei.k(strArr, "arm64-v8a")) {
                    z = false;
                }
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static SecretKey g() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("maya_applock_finger_v1", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            return secretKeyEntry.getSecretKey();
        }
        return null;
    }

    public static InterfaceC4013es1 h(Context context) {
        InterfaceC4013es1 interfaceC4013es1 = b;
        if (interfaceC4013es1 != null) {
            return interfaceC4013es1;
        }
        if (!f()) {
            return new C3478cs1(1, "this process is not arm64-v8a");
        }
        if (i(context)) {
            return new C3478cs1(2, "low-memory phone");
        }
        return null;
    }

    public static boolean i(Context context) {
        Object nu1;
        Object nu2;
        try {
            nu1 = Boolean.valueOf(k(context));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        try {
            nu2 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        return zBooleanValue && !((Boolean) nu2).booleanValue();
    }

    public static long j(Context context, List list, List list2, boolean z, int i) {
        Object nu1;
        long jIncrementAndGet = TapSendActivity.s0.incrementAndGet();
        Intent intentPutParcelableArrayListExtra = new Intent(context, (Class<?>) TapSendActivity.class).putParcelableArrayListExtra("tapsend_files", new ArrayList<>(list));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
        }
        try {
            context.startActivity(intentPutParcelableArrayListExtra.putStringArrayListExtra("tapsend_mimes", new ArrayList<>(arrayList)).putExtra("tapsend_from_voice", z).putExtra("tapsend_request", jIncrementAndGet).putExtra("tapsend_skipped", i).addFlags(805306368));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(!(nu1 instanceof NU1))) {
            AbstractC9172y73.d("screen open_refused");
        }
        return jIncrementAndGet;
    }

    public static boolean k(Context context) {
        Object nu1;
        try {
            nu1 = Boolean.valueOf(Log.isLoggable("MayaLowRam", 2));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (((Boolean) nu1).booleanValue()) {
            return true;
        }
        Object systemService = context.getApplicationContext().getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return false;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        boolean zIsLowRamDevice = activityManager.isLowRamDevice();
        long j = memoryInfo.totalMem;
        if (zIsLowRamDevice) {
            return true;
        }
        return 1 <= j && j < 3221225472L;
    }
}
