package defpackage;

/* JADX INFO: renamed from: ox0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6710ox0 extends AbstractC6978px0 {
    public final C6042mS1 a;

    public C6710ox0(C6042mS1 c6042mS1) {
        this.a = c6042mS1;
    }

    @Override // defpackage.AbstractC6978px0
    public final long a() {
        return this.a.c;
    }

    @Override // defpackage.AbstractC6978px0
    public final String b() {
        return AbstractC1329Mu.h("r:", this.a.a);
    }

    @Override // defpackage.AbstractC6978px0
    public final String c() {
        return this.a.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6710ox0) && AbstractC2894ag3.b(this.a, ((C6710ox0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Remote(remote=" + this.a + ")";
    }
}
