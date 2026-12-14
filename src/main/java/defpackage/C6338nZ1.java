package defpackage;

/* JADX INFO: renamed from: nZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6338nZ1 {
    public final C6070mZ1 a;
    public final C6070mZ1 b;

    public C6338nZ1(C6070mZ1 c6070mZ1, C6070mZ1 c6070mZ2) {
        this.a = c6070mZ1;
        this.b = c6070mZ2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6338nZ1)) {
            return false;
        }
        C6338nZ1 c6338nZ1 = (C6338nZ1) obj;
        return AbstractC2894ag3.b(this.a, c6338nZ1.a) && AbstractC2894ag3.b(this.b, c6338nZ1.b);
    }

    public final int hashCode() {
        C6070mZ1 c6070mZ1 = this.a;
        return this.b.hashCode() + ((c6070mZ1 == null ? 0 : c6070mZ1.hashCode()) * 31);
    }

    public final String toString() {
        return "Range(from=" + this.a + ", to=" + this.b + ")";
    }
}
