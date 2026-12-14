package defpackage;

/* JADX INFO: renamed from: nx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6442nx0 extends AbstractC6978px0 {
    public final C8585vx0 a;

    public C6442nx0(C8585vx0 c8585vx0) {
        this.a = c8585vx0;
    }

    @Override // defpackage.AbstractC6978px0
    public final long a() {
        return this.a.h;
    }

    @Override // defpackage.AbstractC6978px0
    public final String b() {
        return AbstractC1329Mu.h("l:", this.a.a);
    }

    @Override // defpackage.AbstractC6978px0
    public final String c() {
        return this.a.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6442nx0) && AbstractC2894ag3.b(this.a, ((C6442nx0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Local(row=" + this.a + ")";
    }
}
