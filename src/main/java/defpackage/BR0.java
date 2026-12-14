package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BR0 extends DR0 {
    public final String a;

    public BR0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BR0) && AbstractC2894ag3.b(this.a, ((BR0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Seen(words="), this.a, ")");
    }
}
