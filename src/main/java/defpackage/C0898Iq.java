package defpackage;

/* JADX INFO: renamed from: Iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0898Iq implements InterfaceC1002Jq {
    public final EnumC4770hh0 O;

    public C0898Iq(EnumC4770hh0 enumC4770hh0) {
        this.O = enumC4770hh0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0898Iq) && this.O == ((C0898Iq) obj).O;
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    public final String toString() {
        return "Secret(kind=" + this.O + ")";
    }
}
