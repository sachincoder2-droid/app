package defpackage;

/* JADX INFO: renamed from: Dy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0413Dy2 extends AbstractC0517Ey2 {
    public final int a;

    public C0413Dy2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0413Dy2) && this.a == ((C0413Dy2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Vanished(seconds="), this.a, ")");
    }
}
