package defpackage;

/* JADX INFO: renamed from: ys1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9370ys1 {
    public final InterfaceC9102xs1 a;
    public final EnumC0616Fx1 b;

    public C9370ys1(InterfaceC9102xs1 interfaceC9102xs1, EnumC0616Fx1 enumC0616Fx1) {
        this.a = interfaceC9102xs1;
        this.b = enumC0616Fx1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9370ys1)) {
            return false;
        }
        C9370ys1 c9370ys1 = (C9370ys1) obj;
        return AbstractC2894ag3.b(this.a, c9370ys1.a) && this.b == c9370ys1.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Earlier(disk=" + this.a + ", key=" + this.b + ")";
    }
}
