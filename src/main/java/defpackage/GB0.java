package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GB0 extends OB0 {
    public final String a;
    public final boolean b;

    public GB0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GB0)) {
            return false;
        }
        GB0 gb0 = (GB0) obj;
        return AbstractC2894ag3.b(this.a, gb0.a) && this.b == gb0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AlreadyInstalled(label=" + this.a + ", updateOffered=" + this.b + ")";
    }
}
