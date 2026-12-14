package defpackage;

import android.os.Build;

/* JADX INFO: renamed from: d80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3550d80 implements InterfaceC6551oL2 {
    public static boolean c() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J710MN".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-G610M".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    @Override // defpackage.InterfaceC6551oL2
    public final boolean a(InterfaceC1449Ny interfaceC1449Ny, C6129mm c6129mm) {
        if ("Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J400G".equalsIgnoreCase(Build.MODEL)) {
            return c6129mm == C6129mm.e || c6129mm == C6129mm.f;
        }
        return (d() || c()) && c6129mm == C6129mm.e;
    }
}
