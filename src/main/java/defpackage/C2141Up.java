package defpackage;

/* JADX INFO: renamed from: Up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2141Up implements InterfaceC2245Vp {
    public final String a;
    public final boolean b;

    public C2141Up(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2141Up)) {
            return false;
        }
        C2141Up c2141Up = (C2141Up) obj;
        return AbstractC2894ag3.b(this.a, c2141Up.a) && this.b == c2141Up.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Password(password=" + this.a + ", onlyIfDefault=" + this.b + ")";
    }
}
