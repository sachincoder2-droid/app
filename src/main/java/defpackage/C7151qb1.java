package defpackage;

/* JADX INFO: renamed from: qb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7151qb1 extends AbstractC7686sb1 {
    public final C6347nb1 a;

    public C7151qb1(C6347nb1 c6347nb1) {
        this.a = c6347nb1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7151qb1) && AbstractC2894ag3.b(this.a, ((C7151qb1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(option=" + this.a + ")";
    }
}
