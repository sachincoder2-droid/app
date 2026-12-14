package defpackage;

/* JADX INFO: renamed from: Xx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2486Xx0 extends AbstractC2694Zx0 {
    public final String a;

    public C2486Xx0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2486Xx0) && AbstractC2894ag3.b(this.a, ((C2486Xx0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Saved(location="), this.a, ")");
    }
}
