package defpackage;

/* JADX INFO: renamed from: h6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4610h6 extends AbstractC5144j6 {
    public final C4084f8 a;

    public C4610h6(C4084f8 c4084f8) {
        this.a = c4084f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4610h6) && AbstractC2894ag3.b(this.a, ((C4610h6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(setup=" + this.a + ")";
    }
}
