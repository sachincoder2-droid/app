package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2225Vk extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ SimpleDateFormat Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2225Vk(SimpleDateFormat simpleDateFormat, int i) {
        super(1);
        this.P = i;
        this.Q = simpleDateFormat;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strE;
        switch (this.P) {
            case 0:
                C1705Qk c1705Qk = (C1705Qk) obj;
                String str = this.Q.format(new Date(c1705Qk.a));
                String str2 = c1705Qk.b;
                String str3 = c1705Qk.e;
                return str3 != null ? NK.h(AbstractC0094Ax.n("[", str, "] ", str2, " — reply NAHI kiya ("), str3, ")") : NK.h(AbstractC0094Ax.n("[", str, "] ", str2, " — \""), c1705Qk.d, "\"");
            case 1:
                ST2 st2 = (ST2) obj;
                String strH = st2.a;
                if (st2.f) {
                    strH = AbstractC1329Mu.h("Maya → ", strH);
                } else if (st2.e) {
                    strH = AbstractC1329Mu.h("Boss → ", strH);
                }
                StringBuilder sbN = AbstractC0094Ax.n("[", this.Q.format(new Date(st2.c)), "] ", strH, ": ");
                sbN.append(st2.b);
                return sbN.toString();
            case 2:
                C2900ai c2900ai = (C2900ai) obj;
                StringBuilder sbB = AbstractC2868ab2.b("[", this.Q.format(new Date(c2900ai.d)), "] ");
                sbB.append(c2900ai.a);
                sbB.append(" — ");
                sbB.append(c2900ai.b);
                sbB.append(": ");
                sbB.append(c2900ai.c);
                return sbB.toString();
            case 3:
                WI1 wi1 = (WI1) obj;
                String str4 = wi1.b;
                String strConcat = AbstractC8011tn2.o(str4) ^ true ? " — ".concat(str4) : "";
                String str5 = this.Q.format(new Date(wi1.d));
                StringBuilder sb = new StringBuilder("• ");
                AbstractC0707Gu0.p(sb, wi1.a, strConcat, " (", str5);
                sb.append(")");
                return sb.toString();
            default:
                C8453vS1 c8453vS1 = (C8453vS1) obj;
                long j = c8453vS1.c;
                if (j > 0) {
                    strE = AbstractC6079mb1.e(" (", this.Q.format(new Date(j)), ")");
                } else {
                    strE = "";
                }
                return NK.h(new StringBuilder("• "), c8453vS1.b, strE);
        }
    }
}
