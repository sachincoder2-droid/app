package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B60 {
    public final String a;

    public B60(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B60)) {
            return false;
        }
        return this.a.equals(((B60) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return NK.h(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
