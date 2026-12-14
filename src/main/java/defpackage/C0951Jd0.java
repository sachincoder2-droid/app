package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import java.security.SecureRandom;
import javax.crypto.Mac;

/* JADX INFO: renamed from: Jd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0951Jd0 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ C4696hQ1 a;
    public final /* synthetic */ InterfaceC0139Bi0 b;

    public C0951Jd0(C4696hQ1 c4696hQ1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = c4696hQ1;
        this.b = interfaceC0139Bi0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        EnumC0847Id0 enumC0847Id0;
        C4696hQ1 c4696hQ1 = this.a;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
        if (i == 5) {
            enumC0847Id0 = EnumC0847Id0.P;
        } else if (i == 7 || i == 9) {
            enumC0847Id0 = EnumC0847Id0.Q;
        } else if (i != 10) {
            enumC0847Id0 = EnumC0847Id0.S;
        } else {
            enumC0847Id0 = EnumC0847Id0.P;
        }
        AbstractC3553d83.b(c4696hQ1, interfaceC0139Bi0, enumC0847Id0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    /* JADX WARN: Code duplicated, block: B:12:0x0014 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0002, B:5:0x0008, B:15:0x002a, B:12:0x0014), top: B:27:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        Mac mac;
        Object nu1;
        boolean z;
        byte[] bArr;
        if (authenticationResult != null) {
            try {
                BiometricPrompt.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
                if (cryptoObject != null) {
                    mac = cryptoObject.getMac();
                } else {
                    mac = null;
                }
                z = false;
                if (mac == null) {
                    bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    if (mac.doFinal(bArr).length == 32) {
                        z = true;
                    }
                }
                nu1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        } else {
            mac = null;
            z = false;
            if (mac == null) {
                bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                if (mac.doFinal(bArr).length == 32) {
                    z = true;
                }
            }
            nu1 = Boolean.valueOf(z);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        AbstractC3553d83.b(this.a, this.b, ((Boolean) nu1).booleanValue() ? EnumC0847Id0.O : EnumC0847Id0.S);
    }
}
