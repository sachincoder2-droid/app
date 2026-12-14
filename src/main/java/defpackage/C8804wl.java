package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8804wl {
    public final String a;
    public final Class b;
    public final C6750p52 c;
    public final QI2 d;
    public final Size e;

    public C8804wl(String str, Class cls, C6750p52 c6750p52, QI2 qi2, Size size) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.a = str;
        this.b = cls;
        if (c6750p52 == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.c = c6750p52;
        if (qi2 == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.d = qi2;
        this.e = size;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8804wl)) {
            return false;
        }
        C8804wl c8804wl = (C8804wl) obj;
        if (this.a.equals(c8804wl.a) && this.b.equals(c8804wl.b) && this.c.equals(c8804wl.c) && this.d.equals(c8804wl.d)) {
            Size size = c8804wl.e;
            Size size2 = this.e;
            if (size2 == null) {
                if (size == null) {
                    return true;
                }
            } else if (size2.equals(size)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        return iHashCode ^ (size == null ? 0 : size.hashCode());
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.a + ", useCaseType=" + this.b + ", sessionConfig=" + this.c + ", useCaseConfig=" + this.d + ", surfaceResolution=" + this.e + "}";
    }
}
