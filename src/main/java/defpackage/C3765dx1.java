package defpackage;

/* JADX INFO: renamed from: dx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3765dx1 extends AbstractC4301fx1 {
    public final int a;

    public C3765dx1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3765dx1) && this.a == ((C3765dx1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Refused(code="), this.a, ")");
    }
}
