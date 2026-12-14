package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* JADX INFO: renamed from: iX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4990iX extends C8770wd3 {
    @Override // defpackage.C8770wd3
    public final Signature[] G(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
