package defpackage;

import java.time.ZoneId;
import java.util.Map;

/* JADX INFO: renamed from: uZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8213uZ1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C9553zZ1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ ZoneId S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8213uZ1(C9553zZ1 c9553zZ1, long j, ZoneId zoneId, int i) {
        super(1);
        this.P = i;
        this.Q = c9553zZ1;
        this.R = j;
        this.S = zoneId;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strE;
        ZoneId zoneId = this.S;
        long j = this.R;
        C9553zZ1 c9553zZ1 = this.Q;
        switch (this.P) {
            case 0:
                C7409rZ1 c7409rZ1 = (C7409rZ1) obj;
                long j2 = c7409rZ1.a;
                c9553zZ1.getClass();
                String strH = C9553zZ1.h(j2);
                Map map = AbstractC5534kZ1.a;
                return NK.h(AbstractC0094Ax.n("id ", strH, " ", AbstractC5534kZ1.g(c7409rZ1.d, j, zoneId), " \""), c7409rZ1.c, "\"");
            default:
                C7409rZ1 c7409rZ2 = (C7409rZ1) obj;
                String str = c7409rZ2.b == EnumC7142qZ1.WAKEUP ? "wake-up call" : "kaam";
                C6606oZ1 c6606oZ1C = c7409rZ2.c();
                if (c7409rZ2.b()) {
                    long j3 = c7409rZ2.e;
                    if (c6606oZ1C != null) {
                        C3208br2 c3208br2 = C6874pZ1.a;
                        strE = AbstractC6079mb1.f(" (roz ", C6874pZ1.c(c6606oZ1C), " ", AbstractC5534kZ1.e(j3), ")");
                    } else {
                        strE = AbstractC6079mb1.e(" (", AbstractC5534kZ1.e(j3), ")");
                    }
                } else {
                    strE = "";
                }
                String str2 = c7409rZ2.i;
                String strE2 = AbstractC8011tn2.o(str2) ^ true ? AbstractC6079mb1.e(" [pichhli baar: ", AbstractC5868ln2.l0(str2, ':', str2), "]") : "";
                String str3 = c7409rZ2.o ? " [phone kholne ki haan]" : "";
                c9553zZ1.getClass();
                String strH2 = C9553zZ1.h(c7409rZ2.a);
                Map map2 = AbstractC5534kZ1.a;
                String strG = AbstractC5534kZ1.g(c7409rZ2.d, j, zoneId);
                String str4 = c7409rZ2.c;
                String strE3 = AbstractC8011tn2.o(str4) ^ true ? AbstractC6079mb1.e(": \"", str4, "\"") : "";
                StringBuilder sbN = AbstractC0094Ax.n("• id ", strH2, ": ", strG, strE);
                AbstractC0707Gu0.p(sbN, " — ", str, strE3, strE2);
                sbN.append(str3);
                return sbN.toString();
        }
    }
}
