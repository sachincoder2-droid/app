package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: kS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5504kS {
    public static final C5504kS i = new C5504kS(1, false, false, false, false, -1, -1, V50.O);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    public C5504kS(int i2, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        this.a = i2;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j;
        this.g = j2;
        this.h = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C5504kS.class.equals(obj.getClass())) {
            return false;
        }
        C5504kS c5504kS = (C5504kS) obj;
        if (this.b == c5504kS.b && this.c == c5504kS.c && this.d == c5504kS.d && this.e == c5504kS.e && this.f == c5504kS.f && this.g == c5504kS.g && this.a == c5504kS.a) {
            return AbstractC2894ag3.b(this.h, c5504kS.h);
        }
        return false;
    }

    public final int hashCode() {
        int iC = ((((((((AbstractC0094Ax.C(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iC + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + AbstractC6079mb1.r(this.a) + ", requiresCharging=" + this.b + ", requiresDeviceIdle=" + this.c + ", requiresBatteryNotLow=" + this.d + ", requiresStorageNotLow=" + this.e + ", contentTriggerUpdateDelayMillis=" + this.f + ", contentTriggerMaxDelayMillis=" + this.g + ", contentUriTriggers=" + this.h + ", }";
    }

    public C5504kS(C5504kS c5504kS) {
        this.b = c5504kS.b;
        this.c = c5504kS.c;
        this.a = c5504kS.a;
        this.d = c5504kS.d;
        this.e = c5504kS.e;
        this.h = c5504kS.h;
        this.f = c5504kS.f;
        this.g = c5504kS.g;
    }
}
