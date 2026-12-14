package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LI2 {
    public final String a;

    public LI2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LI2) {
            return AbstractC2894ag3.b(this.a, ((LI2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("UrlAnnotation(url="), this.a, ')');
    }
}
