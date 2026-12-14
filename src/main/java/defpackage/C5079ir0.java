package defpackage;

/* JADX INFO: renamed from: ir0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5079ir0 implements InterfaceC5614kr0 {
    public final String a;
    public final boolean b;

    public C5079ir0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5079ir0)) {
            return false;
        }
        C5079ir0 c5079ir0 = (C5079ir0) obj;
        return AbstractC2894ag3.b(this.a, c5079ir0.a) && this.b == c5079ir0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(key=" + this.a + ", passwordDefault=" + this.b + ")";
    }
}
