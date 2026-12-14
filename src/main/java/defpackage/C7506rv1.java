package defpackage;

/* JADX INFO: renamed from: rv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7506rv1 extends E93 {
    public final String b;

    public C7506rv1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7506rv1) && AbstractC2894ag3.b(this.b, ((C7506rv1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.b, ")");
    }
}
