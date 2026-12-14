package defpackage;

import android.widget.Magnifier;

/* JADX INFO: renamed from: gF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4384gF1 implements InterfaceC3848eF1 {
    public final Magnifier a;

    public C4384gF1(Magnifier magnifier) {
        this.a = magnifier;
    }

    @Override // defpackage.InterfaceC3848eF1
    public void a(float f, long j, long j2) {
        this.a.show(C1935Sp1.e(j), C1935Sp1.f(j));
    }

    public final void b() {
        this.a.dismiss();
    }

    public final long c() {
        return Mf3.a(this.a.getWidth(), this.a.getHeight());
    }

    public final void d() {
        this.a.update();
    }
}
