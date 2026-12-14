package defpackage;

/* JADX INFO: renamed from: At2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0081At2 extends P73 {
    public final int b;

    public C0081At2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0081At2) && this.b == ((C0081At2) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Garbage(sw="), this.b, ")");
    }
}
