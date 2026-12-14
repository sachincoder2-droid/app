package defpackage;

import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OR {
    public static boolean a() {
        Conscrypt.Version version = Conscrypt.version();
        if (version.major() != 2) {
            return version.major() > 2;
        }
        if (version.minor() != 1) {
            return version.minor() > 1;
        }
        return version.patch() >= 0;
    }

    public static boolean b() {
        return QR.d;
    }
}
