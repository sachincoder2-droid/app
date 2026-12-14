package defpackage;

/* JADX INFO: renamed from: Sj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1909Sj {
    public boolean a;
    public boolean b;

    public C1909Sj(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public C1909Sj(KA ka, int i) {
        switch (i) {
            case 3:
                this.b = false;
                this.a = ka.d(AbstractC2013Tj.class) != null;
                break;
            default:
                this.a = ka.c(C0299Cw0.class);
                this.b = DZ.a.d(C6320nV.class) != null;
                break;
        }
    }
}
