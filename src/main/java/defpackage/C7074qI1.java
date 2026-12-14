package defpackage;

import java.io.File;

/* JADX INFO: renamed from: qI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7074qI1 {
    public final File a;
    public final Object b = new Object();
    public volatile boolean c;

    public C7074qI1(File file) {
        this.a = file;
    }

    public final C5998mH1 a() {
        C5998mH1 c5998mH1;
        synchronized (this.b) {
            try {
                C3440cj c3440cjB = X53.b(this.a, C3836eC1.p0);
                this.c = X53.e(c3440cjB);
                String str = c3440cjB.a;
                if (str == null || (c5998mH1 = AbstractC3409cc3.a(str)) == null) {
                    c5998mH1 = new C5998mH1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5998mH1;
    }

    public final void b(C5998mH1 c5998mH1) {
        synchronized (this.b) {
            boolean z = this.c;
            boolean z2 = c5998mH1.a == null && c5998mH1.b.isEmpty() && c5998mH1.c.isEmpty() && c5998mH1.d.isEmpty() && c5998mH1.e.isEmpty();
            if (z && z2) {
                return;
            }
            if (Bb3.o(this.a, AbstractC3409cc3.b(c5998mH1))) {
                this.c = false;
            }
        }
    }
}
