package defpackage;

/* JADX INFO: renamed from: yN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9237yN1 extends AbstractC6905pf3 {
    public final int a;

    public C9237yN1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9237yN1) && this.a == ((C9237yN1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Resumed(id="), this.a, ")");
    }
}
