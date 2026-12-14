package defpackage;

/* JADX INFO: renamed from: le1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5826le1 extends AbstractC6731p13 {
    public final String b;

    public C5826le1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5826le1) && AbstractC2894ag3.b(this.b, ((C5826le1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Skipped(reason="), this.b, ")");
    }
}
