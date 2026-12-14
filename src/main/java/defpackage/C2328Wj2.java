package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Wj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2328Wj2 {
    public InterfaceC0139Bi0 c;
    public boolean d;
    public volatile int f;
    public volatile int g;
    public final AtomicInteger a = new AtomicInteger(0);
    public final ArrayList b = new ArrayList();
    public final C4682hN e = Th3.a();

    public final AbstractC8070u13 a(B7 b7) {
        synchronized (this) {
            if (!this.a.compareAndSet(0, 1)) {
                return C2120Uj2.d;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : this.b) {
                sb.append(str);
                this.f++;
                if (!((Boolean) b7.k(str)).booleanValue()) {
                    this.d = true;
                    this.b.clear();
                    return new C2224Vj2(sb.toString());
                }
            }
            this.b.clear();
            this.c = b7;
            return C2120Uj2.e;
        }
    }
}
