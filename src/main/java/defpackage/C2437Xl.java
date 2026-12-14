package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2437Xl extends AbstractC5233jR0 {
    public final long a;
    public final long b;
    public final AbstractC5196jI c;
    public final Integer d;
    public final String e;
    public final List f;
    public final VM1 g;

    public C2437Xl(long j, long j2, C0254Cl c0254Cl, Integer num, String str, ArrayList arrayList) {
        VM1 vm1 = VM1.O;
        this.a = j;
        this.b = j2;
        this.c = c0254Cl;
        this.d = num;
        this.e = str;
        this.f = arrayList;
        this.g = vm1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5233jR0)) {
            return false;
        }
        AbstractC5233jR0 abstractC5233jR0 = (AbstractC5233jR0) obj;
        if (this.a == ((C2437Xl) abstractC5233jR0).a) {
            C2437Xl c2437Xl = (C2437Xl) abstractC5233jR0;
            if (this.b == c2437Xl.b) {
                AbstractC5196jI abstractC5196jI = c2437Xl.c;
                AbstractC5196jI abstractC5196jI2 = this.c;
                if (abstractC5196jI2 != null ? abstractC5196jI2.equals(abstractC5196jI) : abstractC5196jI == null) {
                    Integer num = c2437Xl.d;
                    Integer num2 = this.d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = c2437Xl.e;
                        String str2 = this.e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            List list = c2437Xl.f;
                            List list2 = this.f;
                            if (list2 != null ? list2.equals(list) : list == null) {
                                VM1 vm1 = c2437Xl.g;
                                VM1 vm2 = this.g;
                                if (vm2 == null) {
                                    if (vm1 == null) {
                                        return true;
                                    }
                                } else if (vm2.equals(vm1)) {
                                    return true;
                                }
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
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        AbstractC5196jI abstractC5196jI = this.c;
        int iHashCode = (i ^ (abstractC5196jI == null ? 0 : abstractC5196jI.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        VM1 vm1 = this.g;
        return iHashCode4 ^ (vm1 != null ? vm1.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
