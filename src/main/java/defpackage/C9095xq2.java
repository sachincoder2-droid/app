package defpackage;

/* JADX INFO: renamed from: xq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9095xq2 extends AbstractC0069Aq2 {
    public final String a;

    public C9095xq2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9095xq2) && AbstractC2894ag3.b(this.a, ((C9095xq2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotPossible(why="), this.a, ")");
    }
}
