package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2333Wl extends AbstractC4431gR0 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final AbstractC4797hn1 g;

    public C2333Wl(long j, Integer num, long j2, byte[] bArr, String str, long j3, C3185bm c3185bm) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = c3185bm;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4431gR0)) {
            return false;
        }
        AbstractC4431gR0 abstractC4431gR0 = (AbstractC4431gR0) obj;
        if (this.a == ((C2333Wl) abstractC4431gR0).a && ((num = this.b) != null ? num.equals(((C2333Wl) abstractC4431gR0).b) : ((C2333Wl) abstractC4431gR0).b == null)) {
            C2333Wl c2333Wl = (C2333Wl) abstractC4431gR0;
            if (this.c == c2333Wl.c) {
                if (Arrays.equals(this.d, abstractC4431gR0 instanceof C2333Wl ? ((C2333Wl) abstractC4431gR0).d : c2333Wl.d)) {
                    String str = c2333Wl.e;
                    String str2 = this.e;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f == c2333Wl.f) {
                            AbstractC4797hn1 abstractC4797hn1 = c2333Wl.g;
                            AbstractC4797hn1 abstractC4797hn2 = this.g;
                            if (abstractC4797hn2 == null) {
                                if (abstractC4797hn1 == null) {
                                    return true;
                                }
                            } else if (abstractC4797hn2.equals(abstractC4797hn1)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j2 = this.c;
        int iHashCode2 = (((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f;
        int i2 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        AbstractC4797hn1 abstractC4797hn1 = this.g;
        return i2 ^ (abstractC4797hn1 != null ? abstractC4797hn1.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
