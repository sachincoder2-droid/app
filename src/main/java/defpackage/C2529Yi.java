package defpackage;

/* JADX INFO: renamed from: Yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2529Yi {
    public final C6586oU1 a;

    public C2529Yi(C6586oU1 c6586oU1) {
        this.a = c6586oU1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2529Yi) {
            return AbstractC2894ag3.b(this.a, ((C2529Yi) obj).a) && AbstractC2894ag3.b(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.a + ", loaderKey=null)";
    }
}
