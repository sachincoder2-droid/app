package defpackage;

/* JADX INFO: renamed from: mt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6160mt2 extends F73 {
    public final R73 b;

    public C6160mt2(R73 r73) {
        this.b = r73;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6160mt2) && AbstractC2894ag3.b(this.b, ((C6160mt2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Refused(answer=" + this.b + ")";
    }
}
