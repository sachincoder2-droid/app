package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9307ye {
    public final int a;
    public final NY b;
    public final InterfaceC2405Xd c;
    public final String d;

    public C9307ye(NY ny, InterfaceC2405Xd interfaceC2405Xd, String str) {
        this.b = ny;
        this.c = interfaceC2405Xd;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{ny, interfaceC2405Xd, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9307ye)) {
            return false;
        }
        C9307ye c9307ye = (C9307ye) obj;
        return I73.c(this.b, c9307ye.b) && I73.c(this.c, c9307ye.c) && I73.c(this.d, c9307ye.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
