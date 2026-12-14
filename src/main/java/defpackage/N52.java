package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class N52 extends Yh3 {
    public final String b;

    public N52(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N52) && AbstractC2894ag3.b(this.b, ((N52) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Open(key="), this.b, ")");
    }
}
