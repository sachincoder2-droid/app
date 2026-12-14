package defpackage;

/* JADX INFO: renamed from: jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5325jm {
    public final C8157uL1 a;
    public final InterfaceC1446Nx0 b;

    public C5325jm(C8157uL1 c8157uL1, InterfaceC1446Nx0 interfaceC1446Nx0) {
        if (c8157uL1 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.a = c8157uL1;
        if (interfaceC1446Nx0 == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.b = interfaceC1446Nx0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5325jm)) {
            return false;
        }
        C5325jm c5325jm = (C5325jm) obj;
        return this.a.equals(c5325jm.a) && this.b.equals(c5325jm.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.a + ", imageProxy=" + this.b + "}";
    }
}
