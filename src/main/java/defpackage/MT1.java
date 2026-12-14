package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class MT1 extends AbstractC5952m63 {
    public final /* synthetic */ C0432Ed1 a;
    public final /* synthetic */ File b;

    public MT1(C0432Ed1 c0432Ed1, File file) {
        this.a = c0432Ed1;
        this.b = file;
    }

    @Override // defpackage.AbstractC5952m63
    public final long e() {
        return this.b.length();
    }

    @Override // defpackage.AbstractC5952m63
    public final C0432Ed1 f() {
        return this.a;
    }

    @Override // defpackage.AbstractC5952m63
    public final void k(InterfaceC2365Wt interfaceC2365Wt) {
        Logger logger = AbstractC6951pq1.a;
        C2217Vi c2217Vi = new C2217Vi(1, new FileInputStream(this.b), PB2.d);
        try {
            interfaceC2365Wt.S(c2217Vi);
            AbstractC8254uh3.a(c2217Vi, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(c2217Vi, th);
                throw th2;
            }
        }
    }
}
