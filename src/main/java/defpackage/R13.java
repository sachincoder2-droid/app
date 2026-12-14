package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class R13 extends ClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        return Objects.equals(str, "com.google.android.gms.iid.MessengerCompat") ? O23.class : super.loadClass(str, z);
    }
}
