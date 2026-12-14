package defpackage;

/* JADX INFO: renamed from: eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4003eq implements InterfaceC4539gq {
    public final EnumC3468cq a;

    public C4003eq(EnumC3468cq enumC3468cq) {
        this.a = enumC3468cq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4003eq) && this.a == ((C4003eq) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(why=" + this.a + ")";
    }
}
