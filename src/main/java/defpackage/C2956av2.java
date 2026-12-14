package defpackage;

/* JADX INFO: renamed from: av2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2956av2 extends AbstractC4624h83 {
    public final R73 b;

    public C2956av2(R73 r73) {
        this.b = r73;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2956av2) && AbstractC2894ag3.b(this.b, ((C2956av2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "TapRefused(answer=" + this.b + ")";
    }
}
