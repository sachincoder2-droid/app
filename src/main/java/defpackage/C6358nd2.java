package defpackage;

/* JADX INFO: renamed from: nd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6358nd2 implements InterfaceC9305yd2 {
    public final EnumC3468cq a;

    public C6358nd2(EnumC3468cq enumC3468cq) {
        this.a = enumC3468cq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6358nd2) && this.a == ((C6358nd2) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Bluetooth(why=" + this.a + ")";
    }
}
