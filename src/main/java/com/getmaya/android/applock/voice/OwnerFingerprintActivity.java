package com.getmaya.android.applock.voice;

import android.app.Activity;
import android.content.DialogInterface;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.getmaya.android.R;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;
import defpackage.AbstractC8765wc3;
import defpackage.C4682hN;
import defpackage.C8211uZ;
import defpackage.EnumC2379Ww1;
import defpackage.GD0;
import defpackage.InterfaceC4414gN;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.R0;
import defpackage.UG2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/getmaya/android/applock/voice/OwnerFingerprintActivity;", "Landroid/app/Activity;", "<init>", "()V", "GD0", "Ww1", "app_release"}, k = 1, mv = {1, 9, 0})
public final class OwnerFingerprintActivity extends Activity {
    public static final GD0 P = new GD0(6);
    public static volatile InterfaceC4414gN Q;
    public static volatile InterfaceC4414gN R;
    public static volatile WeakReference S;
    public CancellationSignal O;

    public final void a(EnumC2379Ww1 enumC2379Ww1) {
        InterfaceC4414gN interfaceC4414gN = Q;
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(enumC2379Ww1);
        }
        if (isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [Rw1] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object nu1;
        super.onCreate(bundle);
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            setShowWhenLocked(true);
        }
        S = new WeakReference(this);
        EnumC2379Ww1 enumC2379Ww1 = EnumC2379Ww1.UNAVAILABLE;
        if (i < 29) {
            a(enumC2379Ww1);
            return;
        }
        try {
            R0.s();
            BiometricPrompt.Builder confirmationRequired = R0.g(this).setTitle(AbstractC8765wc3.h(this, R.string.system_lockvoice_finger_title, new Object[0])).setSubtitle(AbstractC8765wc3.h(this, R.string.system_lockvoice_finger_subtitle, new Object[0])).setNegativeButton(AbstractC8765wc3.h(this, R.string.system_lockvoice_finger_cancel, new Object[0]), getMainExecutor(), new DialogInterface.OnClickListener() { // from class: Rw1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    GD0 gd0 = OwnerFingerprintActivity.P;
                    this.a.a(EnumC2379Ww1.CANCELLED);
                }
            }).setConfirmationRequired(false);
            if (i >= 30) {
                confirmationRequired.setAllowedAuthenticators(15);
            }
            CancellationSignal cancellationSignal = new CancellationSignal();
            this.O = cancellationSignal;
            confirmationRequired.build().authenticate(cancellationSignal, getMainExecutor(), new C8211uZ(this, 1));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            a(enumC2379Ww1);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        try {
            CancellationSignal cancellationSignal = this.O;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
        } catch (Throwable unused) {
        }
        InterfaceC4414gN interfaceC4414gN = Q;
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(EnumC2379Ww1.CANCELLED);
        }
        WeakReference weakReference = S;
        if ((weakReference != null ? (OwnerFingerprintActivity) weakReference.get() : null) == this) {
            S = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        InterfaceC4414gN interfaceC4414gN = R;
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(UG2.a);
        }
    }
}
