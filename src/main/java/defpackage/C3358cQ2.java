package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: cQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3358cQ2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ C4965iQ2 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C5766lQ1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C5766lQ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3358cQ2(long j, long j2, C4965iQ2 c4965iQ2, long j3, C5766lQ1 c5766lQ1, boolean z, C5766lQ1 c5766lQ2) {
        super(2);
        this.P = j;
        this.Q = j2;
        this.R = c4965iQ2;
        this.S = j3;
        this.T = c5766lQ1;
        this.U = z;
        this.V = c5766lQ2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4429gQ2 c4429gQ2;
        EnumC4161fQ2 enumC4161fQ2;
        String str;
        C5499kQ2 c5499kQ2 = (C5499kQ2) obj;
        ((Number) obj2).longValue();
        Set set = C5767lQ2.a;
        C4965iQ2 c4965iQ2 = this.R;
        boolean z = c4965iQ2.a;
        long j = this.Q;
        if (!z) {
            c4429gQ2 = new C4429gQ2(null, false, "hotword_off");
        } else if (c4965iQ2.b) {
            c4429gQ2 = new C4429gQ2(null, false, "models_held");
        } else {
            long j2 = c5499kQ2.B;
            long j3 = this.P;
            long j4 = this.S;
            boolean zF = C5767lQ2.f(j2, j3, j4);
            boolean z2 = c4965iQ2.f;
            if (!zF || z2) {
                long j5 = c5499kQ2.a;
                if (j5 == 0 || j3 - j5 < j4) {
                    c4429gQ2 = new C4429gQ2(null, false, "watching");
                } else if (C5767lQ2.f(c5499kQ2.j, j3, j4)) {
                    c4429gQ2 = new C4429gQ2(null, false, "woke");
                } else if (!C5767lQ2.f(c5499kQ2.k, j3, j4)) {
                    c4429gQ2 = new C4429gQ2(null, false, "not_used");
                } else if (z2) {
                    c4429gQ2 = new C4429gQ2(null, false, "assistant_card");
                } else {
                    if (!c4965iQ2.c || C5767lQ2.f(c5499kQ2.l, j3, j4)) {
                        enumC4161fQ2 = EnumC4161fQ2.MIC_PERMISSION;
                    } else if (C5767lQ2.f(c5499kQ2.n, j3, j4)) {
                        enumC4161fQ2 = EnumC4161fQ2.MIC_SILENCED;
                    } else if (C5767lQ2.f(c5499kQ2.m, j3, j4)) {
                        enumC4161fQ2 = EnumC4161fQ2.MIC_BUSY;
                    } else if (C5767lQ2.f(c5499kQ2.p, j3, j4)) {
                        enumC4161fQ2 = EnumC4161fQ2.LEASE;
                    } else if (!C5767lQ2.f(c5499kQ2.o, j3, j4) || c4965iQ2.d) {
                        enumC4161fQ2 = (C5767lQ2.f(c5499kQ2.o, j3, j4) && c4965iQ2.e) ? EnumC4161fQ2.AUTOSTART : null;
                    } else {
                        enumC4161fQ2 = EnumC4161fQ2.BATTERY;
                    }
                    if (enumC4161fQ2 == null) {
                        c4429gQ2 = new C4429gQ2(null, false, "no_cause");
                    } else {
                        String strB = C5767lQ2.b(c5499kQ2, j);
                        c4429gQ2 = new C4429gQ2(enumC4161fQ2, strB.equals("shown"), strB);
                    }
                }
            } else {
                String strB2 = C5767lQ2.b(c5499kQ2, j);
                c4429gQ2 = new C4429gQ2(EnumC4161fQ2.SWIPE_KILL, strB2.equals("shown"), strB2);
            }
        }
        this.T.O = c4429gQ2;
        boolean z3 = this.U;
        String str2 = c4429gQ2.c;
        if (!z3) {
            if (C5767lQ2.c.contains(str2)) {
                return c5499kQ2;
            }
            if (c5499kQ2.y == j) {
                if (AbstractC2894ag3.b(c5499kQ2.z, C5767lQ2.h(c4429gQ2))) {
                    return c5499kQ2;
                }
            }
        }
        long j6 = c5499kQ2.j;
        long j7 = this.P;
        String strA = C5767lQ2.a(j6, j7);
        String strA2 = C5767lQ2.a(c5499kQ2.k, j7);
        EnumC4161fQ2 enumC4161fQ3 = c4429gQ2.a;
        if (enumC4161fQ3 == null || (str = enumC4161fQ3.O) == null) {
            str = "none";
        }
        this.V.O = AbstractC3708dj.j(AbstractC1329Mu.i(str, " hint=", str2, AbstractC0094Ax.n("WAKE health check: last wake ", strA, ", last button ", strA2, ", cause=")), z3 ? AbstractC2951au1.f(this.S / 60000, " (test window ", " min)") : "");
        return C5499kQ2.a(c5499kQ2, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0, 0L, 0L, this.Q, C5767lQ2.h(c4429gQ2), 0L, 0L, 218103807);
    }
}
