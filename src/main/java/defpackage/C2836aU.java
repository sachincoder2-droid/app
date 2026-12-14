package defpackage;

/* JADX INFO: renamed from: aU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2836aU {
    public final C9126xy1 a = T03.h(XT.a, H53.Y);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2836aU) {
            return AbstractC2894ag3.b((ZT) ((C2836aU) obj).a.getValue(), (ZT) this.a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((ZT) this.a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((ZT) this.a.getValue()) + ')';
    }
}
