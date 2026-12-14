package defpackage;

/* JADX INFO: renamed from: dH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3588dH0 implements Comparable {
    public static final C3588dH0 P = new C3588dH0();
    public final int O;

    public C3588dH0() {
        if (!new ZB0(0, 255, 1).e(1) || !new ZB0(0, 255, 1).e(9) || !new ZB0(0, 255, 1).e(24)) {
            throw new IllegalArgumentException("Version components are out of range: 1.9.24".toString());
        }
        this.O = 67864;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.O - ((C3588dH0) obj).O;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C3588dH0 c3588dH0 = obj instanceof C3588dH0 ? (C3588dH0) obj : null;
        return c3588dH0 != null && this.O == c3588dH0.O;
    }

    public final int hashCode() {
        return this.O;
    }

    public final String toString() {
        return "1.9.24";
    }
}
