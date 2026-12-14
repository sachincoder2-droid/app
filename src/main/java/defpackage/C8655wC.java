package defpackage;

import java.io.File;

/* JADX INFO: renamed from: wC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8655wC {
    public final File a;
    public final Object b = new Object();
    public boolean c;

    public C8655wC(File file) {
        this.a = file;
    }

    public final boolean a(IA ia) {
        synchronized (this.b) {
            boolean z = ia.c == null && ia.d == 0 && ia.e == 0;
            if (this.c && z) {
                return false;
            }
            return Bb3.o(this.a, AbstractC8249ug3.b(ia));
        }
    }
}
