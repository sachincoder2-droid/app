package defpackage;

import android.os.Build;

/* JADX INFO: renamed from: gL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4409gL2 implements InterfaceC6551oL2 {
    @Override // defpackage.InterfaceC6551oL2
    public final boolean a(InterfaceC1449Ny interfaceC1449Ny, C6129mm c6129mm) {
        return ("positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) && interfaceC1449Ny.c() == 0 && c6129mm == C6129mm.c;
    }

    @Override // defpackage.InterfaceC6551oL2
    public final boolean b() {
        return false;
    }
}
