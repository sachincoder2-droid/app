package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P7 extends S7 {
    public final String a;

    public P7(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P7) && AbstractC2894ag3.b(this.a, ((P7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Aborted(text="), this.a, ")");
    }
}
