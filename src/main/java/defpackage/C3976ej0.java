package defpackage;

/* JADX INFO: renamed from: ej0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3976ej0 implements InterfaceC4780hj0 {
    public final EnumC3441cj0 a;

    public C3976ej0(EnumC3441cj0 enumC3441cj0) {
        this.a = enumC3441cj0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3976ej0) && this.a == ((C3976ej0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(reason=" + this.a + ")";
    }
}
