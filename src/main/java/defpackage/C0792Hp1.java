package defpackage;

/* JADX INFO: renamed from: Hp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0792Hp1 extends AbstractC1104Kp1 {
    public final EnumC0323Dc0 a;

    public C0792Hp1(EnumC0323Dc0 enumC0323Dc0) {
        this.a = enumC0323Dc0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0792Hp1) && this.a == ((C0792Hp1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AckFailure(why=" + this.a + ")";
    }
}
