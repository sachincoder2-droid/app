package defpackage;

/* JADX INFO: renamed from: nN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6290nN1 extends AbstractC7094qN1 {
    public final EnumC8012to a;

    public C6290nN1(EnumC8012to enumC8012to) {
        this.a = enumC8012to;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6290nN1) && this.a == ((C6290nN1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotShown(background=" + this.a + ")";
    }
}
