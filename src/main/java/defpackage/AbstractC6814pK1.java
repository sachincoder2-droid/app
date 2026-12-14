package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: pK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6814pK1 {
    public static final C0715Gw0 a;

    static {
        a = Build.FINGERPRINT.toLowerCase(Locale.ROOT).equals("robolectric") ? new C0715Gw0(8) : null;
    }
}
