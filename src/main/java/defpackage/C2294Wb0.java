package defpackage;

/* JADX INFO: renamed from: Wb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2294Wb0 {
    public final float a;
    public final InterfaceC1262Md0 b;

    public C2294Wb0(float f, InterfaceC1262Md0 interfaceC1262Md0) {
        this.a = f;
        this.b = interfaceC1262Md0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2294Wb0)) {
            return false;
        }
        C2294Wb0 c2294Wb0 = (C2294Wb0) obj;
        return Float.compare(this.a, c2294Wb0.a) == 0 && AbstractC2894ag3.b(this.b, c2294Wb0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
