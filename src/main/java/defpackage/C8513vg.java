package defpackage;

/* JADX INFO: renamed from: vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8513vg extends AbstractC9049xg {
    public final EnumC8012to a;

    public C8513vg(EnumC8012to enumC8012to) {
        this.a = enumC8012to;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8513vg) && this.a == ((C8513vg) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotArrived(background=" + this.a + ")";
    }
}
