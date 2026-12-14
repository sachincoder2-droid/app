package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J5 implements K5 {
    public final String a;

    public J5(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J5) && AbstractC2894ag3.b(this.a, ((J5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Retry(note="), this.a, ")");
    }
}
