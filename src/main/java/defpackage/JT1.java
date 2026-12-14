package defpackage;

import android.os.Build;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class JT1 implements InterfaceC6551oL2 {
    public static boolean c() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "HMA-L29".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean d() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "LYA-AL00".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean e() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER) && Arrays.asList("JNY-L21A", "JNY-L01A", "JNY-L21B", "JNY-L22A", "JNY-L02A", "JNY-L22B", "JNY-LX1").contains(Build.MODEL.toUpperCase(Locale.US));
    }

    @Override // defpackage.InterfaceC6551oL2
    public final boolean a(InterfaceC1449Ny interfaceC1449Ny, C6129mm c6129mm) {
        if (c() || d()) {
            return c6129mm == C6129mm.f;
        }
        if ("Vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL)) {
            return c6129mm == C6129mm.d || c6129mm == C6129mm.e;
        }
        if (e()) {
            return interfaceC1449Ny.c() == 0 && (c6129mm == C6129mm.e || c6129mm == C6129mm.d);
        }
        return false;
    }

    @Override // defpackage.InterfaceC6551oL2
    public final boolean b() {
        return c() || d() || e();
    }
}
