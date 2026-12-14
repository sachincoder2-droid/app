package defpackage;

/* JADX INFO: renamed from: ks0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5618ks0 extends AbstractC6958ps0 {
    public final String a;

    public C5618ks0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5618ks0) && AbstractC2894ag3.b(this.a, ((C5618ks0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Malformed(why="), this.a, ")");
    }
}
