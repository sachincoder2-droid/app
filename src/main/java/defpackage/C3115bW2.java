package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: renamed from: bW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3115bW2 implements InterfaceC2896ah0 {
    public final C6595oW2 a;
    public final InterfaceC2626Zg0 b;
    public final C9274yW2 c;

    static {
        Ki3.U("WMFgUpdater");
    }

    public C3115bW2(WorkDatabase workDatabase, InterfaceC2626Zg0 interfaceC2626Zg0, C6595oW2 c6595oW2) {
        this.b = interfaceC2626Zg0;
        this.a = c6595oW2;
        this.c = workDatabase.u();
    }
}
