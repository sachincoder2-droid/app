package defpackage;

/* JADX INFO: renamed from: zx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9658zx1 implements InterfaceC0096Ax1 {
    public final S60 a;

    public C9658zx1(S60 s60) {
        this.a = s60;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9658zx1) && AbstractC2894ag3.b(this.a, ((C9658zx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Use(source=" + this.a + ")";
    }
}
