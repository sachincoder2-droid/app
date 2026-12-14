package defpackage;

/* JADX INFO: renamed from: zq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9631zq2 extends AbstractC0069Aq2 {
    public final EnumC0277Cq2 a;

    public C9631zq2(EnumC0277Cq2 enumC0277Cq2) {
        this.a = enumC0277Cq2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9631zq2) && this.a == ((C9631zq2) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PressedNotConfirmed(screen=" + this.a + ")";
    }
}
