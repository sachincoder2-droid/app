package defpackage;

/* JADX INFO: renamed from: Rj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1807Rj1 extends KO0 {
    @Override // defpackage.KO0
    public final void h(Object obj) {
        KO0.a("setValue");
        this.g++;
        this.e = obj;
        b(null);
    }

    public final void i(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == KO0.k;
            this.f = obj;
        }
        if (z) {
            C6380ni.d().e(this.j);
        }
    }
}
