package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AU1 {
    public final String a;
    public final boolean b;

    public AU1(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AU1)) {
            return false;
        }
        AU1 au1 = (AU1) obj;
        return AbstractC2894ag3.b(this.a, au1.a) && this.b == au1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Accepted(text=" + this.a + ", table=" + this.b + ")";
    }
}
