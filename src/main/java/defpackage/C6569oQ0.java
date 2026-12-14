package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;

/* JADX INFO: renamed from: oQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6569oQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ File U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569oQ0(Context context, String str, File file, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = file;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6569oQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6569oQ0(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:16:0x002e, B:21:0x003f, B:23:0x0045, B:19:0x0037), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        CharSequence charSequenceLoadLabel;
        Gg3.i(obj);
        Context context = this.S;
        File file = this.U;
        PackageManager packageManager = context.getPackageManager();
        try {
            nu1 = packageManager.getPackageArchiveInfo(file.getPath(), 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        PackageInfo packageInfo = (PackageInfo) nu1;
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            if (applicationInfo == null) {
                applicationInfo.publicSourceDir = file.getPath();
            }
            if (applicationInfo != null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null) {
                nu2 = null;
            } else {
                nu2 = charSequenceLoadLabel.toString();
            }
        } else {
            try {
                applicationInfo.sourceDir = file.getPath();
                if (applicationInfo == null) {
                    applicationInfo.publicSourceDir = file.getPath();
                }
                if (applicationInfo != null) {
                    nu2 = null;
                } else {
                    nu2 = null;
                }
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        String str = (String) nu2;
        if (str == null) {
            str = "";
        }
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        String str2 = packageInfo.packageName;
        if (str2 == null) {
            return null;
        }
        if (AbstractC8011tn2.o(str)) {
            str = packageInfo.packageName;
        }
        return new C1058Ke(this.T, longVersionCode, str2, str);
    }
}
