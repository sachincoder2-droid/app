package defpackage;

/* JADX INFO: renamed from: Vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2229Vl {
    public final InterfaceC6289nN0 a;
    public final C0414Dz b;

    public C2229Vl(InterfaceC6289nN0 interfaceC6289nN0, C0414Dz c0414Dz) {
        if (interfaceC6289nN0 == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.a = interfaceC6289nN0;
        if (c0414Dz == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.b = c0414Dz;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2229Vl)) {
            return false;
        }
        C2229Vl c2229Vl = (C2229Vl) obj;
        return this.a.equals(c2229Vl.a) && this.b.equals(c2229Vl.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Key{lifecycleOwner=" + this.a + ", cameraId=" + this.b + "}";
    }
}
