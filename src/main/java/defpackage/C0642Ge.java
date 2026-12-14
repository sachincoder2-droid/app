package defpackage;

/* JADX INFO: renamed from: Ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0642Ge implements InterfaceC0850Ie {
    public final int a;

    public C0642Ge(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0642Ge) && this.a == ((C0642Ge) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Ok(models="), this.a, ")");
    }
}
