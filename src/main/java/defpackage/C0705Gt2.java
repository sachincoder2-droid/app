package defpackage;

/* JADX INFO: renamed from: Gt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0705Gt2 extends R73 {
    public final int a;

    public C0705Gt2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0705Gt2) && this.a == ((C0705Gt2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("NotOurs(sw="), this.a, ")");
    }
}
