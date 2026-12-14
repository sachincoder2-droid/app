package defpackage;

/* JADX INFO: renamed from: Wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2293Wb implements InterfaceC8685wJ1 {
    public final int b;

    public C2293Wb(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return C2293Wb.class.equals(obj != null ? obj.getClass() : null) && this.b == ((C2293Wb) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("AndroidPointerIcon(type="), this.b, ')');
    }
}
