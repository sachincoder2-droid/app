package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3229bx {
    public Object a;
    public C4031ex b;
    public C5782lU1 c;
    public boolean d;

    public final void a(Runnable runnable, Executor executor) {
        C5782lU1 c5782lU1 = this.c;
        if (c5782lU1 != null) {
            c5782lU1.a(runnable, executor);
        }
    }

    public final boolean b(Object obj) {
        this.d = true;
        C4031ex c4031ex = this.b;
        boolean z = c4031ex != null && c4031ex.P.i(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final boolean c(Throwable th) {
        this.d = true;
        C4031ex c4031ex = this.b;
        boolean z = c4031ex != null && c4031ex.P.j(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        C5782lU1 c5782lU1;
        C4031ex c4031ex = this.b;
        if (c4031ex != null) {
            C3763dx c3763dx = c4031ex.P;
            if (!c3763dx.isDone()) {
                c3763dx.j(new S("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 2));
            }
        }
        if (this.d || (c5782lU1 = this.c) == null) {
            return;
        }
        c5782lU1.i(null);
    }
}
