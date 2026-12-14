package defpackage;

/* JADX INFO: renamed from: sd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7697sd2 implements InterfaceC9305yd2 {
    public final C5286jd2 a;
    public final boolean b;

    public C7697sd2(C5286jd2 c5286jd2, boolean z) {
        this.a = c5286jd2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7697sd2)) {
            return false;
        }
        C7697sd2 c7697sd2 = (C7697sd2) obj;
        return AbstractC2894ag3.b(this.a, c7697sd2.a) && this.b == c7697sd2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(device=" + this.a + ", isNew=" + this.b + ")";
    }
}
