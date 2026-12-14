package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;

/* JADX INFO: renamed from: uZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8211uZ extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C8211uZ(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        EnumC7943tZ enumC7943tZ;
        EnumC2379Ww1 enumC2379Ww1;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) ((InterfaceC2232Vl2) obj).getValue();
                if (i == 5) {
                    enumC7943tZ = EnumC7943tZ.P;
                } else if (i == 7 || i == 9) {
                    enumC7943tZ = EnumC7943tZ.Q;
                } else if (i != 10) {
                    enumC7943tZ = EnumC7943tZ.R;
                } else {
                    enumC7943tZ = EnumC7943tZ.P;
                }
                interfaceC0139Bi0.k(enumC7943tZ);
                break;
            default:
                OwnerFingerprintActivity ownerFingerprintActivity = (OwnerFingerprintActivity) obj;
                if (i == 5) {
                    enumC2379Ww1 = EnumC2379Ww1.CANCELLED;
                } else if (i == 7 || i == 9) {
                    enumC2379Ww1 = EnumC2379Ww1.FAILED;
                } else if (i != 10) {
                    enumC2379Ww1 = EnumC2379Ww1.UNAVAILABLE;
                } else {
                    enumC2379Ww1 = EnumC2379Ww1.CANCELLED;
                }
                GD0 gd0 = OwnerFingerprintActivity.P;
                ownerFingerprintActivity.a(enumC2379Ww1);
                break;
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ((InterfaceC0139Bi0) ((InterfaceC2232Vl2) obj).getValue()).k(EnumC7943tZ.O);
                break;
            default:
                EnumC2379Ww1 enumC2379Ww1 = EnumC2379Ww1.PASSED;
                GD0 gd0 = OwnerFingerprintActivity.P;
                ((OwnerFingerprintActivity) obj).a(enumC2379Ww1);
                break;
        }
    }
}
