package defpackage;

import java.util.List;

/* JADX INFO: renamed from: b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3004b6 {
    public final String a;
    public final List b;
    public final int c;
    public final String d;
    public final Integer e;
    public final String f;

    public C3004b6(String str, List list, int i, String str2, Integer num, String str3) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = str2;
        this.e = num;
        this.f = str3;
    }

    public static C3004b6 a(C3004b6 c3004b6, List list, int i, String str, Integer num, String str2, int i2) {
        if ((i2 & 2) != 0) {
            list = c3004b6.b;
        }
        List list2 = list;
        if ((i2 & 4) != 0) {
            i = c3004b6.c;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str = c3004b6.d;
        }
        String str3 = str;
        if ((i2 & 16) != 0) {
            num = c3004b6.e;
        }
        Integer num2 = num;
        if ((i2 & 32) != 0) {
            str2 = c3004b6.f;
        }
        return new C3004b6(c3004b6.a, list2, i3, str3, num2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3004b6)) {
            return false;
        }
        C3004b6 c3004b6 = (C3004b6) obj;
        return AbstractC2894ag3.b(this.a, c3004b6.a) && AbstractC2894ag3.b(this.b, c3004b6.b) && this.c == c3004b6.c && AbstractC2894ag3.b(this.d, c3004b6.d) && AbstractC2894ag3.b(this.e, c3004b6.e) && AbstractC2894ag3.b(this.f, c3004b6.f);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0707Gu0.j(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), this.d, 31);
        Integer num = this.e;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AgentTaskState(title=");
        sb.append(this.a);
        sb.append(", steps=");
        sb.append(this.b);
        sb.append(", phase=");
        switch (this.c) {
            case 1:
                str = "PLANNING";
                break;
            case 2:
                str = "RUNNING";
                break;
            case 3:
                str = "WAITING_CONFIRM";
                break;
            case 4:
                str = "DONE";
                break;
            case 5:
                str = "FAILED";
                break;
            case 6:
                str = "CANCELLED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", statusLine=");
        sb.append(this.d);
        sb.append(", currentStepId=");
        sb.append(this.e);
        sb.append(", captionPreview=");
        return NK.h(sb, this.f, ")");
    }

    public /* synthetic */ C3004b6(int i, int i2, String str, String str2, List list) {
        this(str, list, i, (i2 & 8) != 0 ? "" : str2, null, null);
    }
}
