package defpackage;

import android.os.Build;

/* JADX INFO: renamed from: k50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5408k50 extends AbstractC7291r63 {
    public final /* synthetic */ C5676l50 c;

    public C5408k50(C5676l50 c5676l50) {
        this.c = c5676l50;
    }

    @Override // defpackage.AbstractC7291r63
    public final void b(Throwable th) {
        this.c.a.e(th);
    }

    @Override // defpackage.AbstractC7291r63
    public final void c(C6956pr2 c6956pr2) {
        C5676l50 c5676l50 = this.c;
        c5676l50.c = c6956pr2;
        C6956pr2 c6956pr3 = c5676l50.c;
        C6748p50 c6748p50 = c5676l50.a;
        c5676l50.b = new C7398rW2(c6956pr3, c6748p50.g, c6748p50.i, Build.VERSION.SDK_INT >= 34 ? AbstractC8623w50.a() : AbstractC8363v63.b());
        c5676l50.a.f();
    }
}
