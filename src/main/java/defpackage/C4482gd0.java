package defpackage;

/* JADX INFO: renamed from: gd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4482gd0 extends AbstractC5018id0 {
    public final C9036xd1 a;

    public C4482gd0(C9036xd1 c9036xd1) {
        this.a = c9036xd1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4482gd0) && AbstractC2894ag3.b(this.a, ((C4482gd0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Item(item=" + this.a + ")";
    }
}
