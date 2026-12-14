package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2613Zd {
    public static final C2613Zd a = new C2613Zd();

    public final File a(Context context) {
        return context.getNoBackupFilesDir();
    }
}
