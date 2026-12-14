package defpackage;

/* JADX INFO: renamed from: Fs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0596Fs1 implements InterfaceC0804Hs1 {
    public final C0908Is1 a;
    public final boolean b;

    public C0596Fs1(C0908Is1 c0908Is1, boolean z) {
        this.a = c0908Is1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0596Fs1)) {
            return false;
        }
        C0596Fs1 c0596Fs1 = (C0596Fs1) obj;
        return AbstractC2894ag3.b(this.a, c0596Fs1.a) && this.b == c0596Fs1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Done(pack=" + this.a + ", sourceRemoved=" + this.b + ")";
    }
}
