package defpackage;

import java.io.File;
import java.util.Locale;

/* JADX INFO: renamed from: Aa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0004Aa1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3937eb1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ boolean e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0004Aa1(C3937eb1 c3937eb1, long j, long j2, String str, String str2, boolean z, boolean z2, String str3, boolean z3, String str4, boolean z4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3937eb1;
        this.V = j;
        this.W = j2;
        this.X = str;
        this.Y = str2;
        this.Z = z;
        this.a0 = z2;
        this.b0 = str3;
        this.c0 = z3;
        this.d0 = str4;
        this.e0 = z4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0004Aa1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0004Aa1 c0004Aa1 = new C0004Aa1(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
        c0004Aa1.T = obj;
        return c0004Aa1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2627Zg1 c2627Zg1;
        C4176fU1 c4176fU1;
        J02 j02;
        ZI zi;
        C5183jE2 c5183jE2;
        BW0 bw0;
        String str;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(2500L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        long j = this.U.i1;
        long j2 = this.V;
        UG2 ug2 = UG2.a;
        if (j > j2 || C4133fJ2.b.get() != this.W) {
            AbstractC3806e6.c("STALL skip=not_quiet");
            return ug2;
        }
        String str2 = this.X;
        String str3 = this.Y;
        int i2 = this.U.F0.get();
        boolean z = this.U.k1 == this.W || K42.a();
        boolean z2 = this.U.E0 && !this.Z;
        boolean z3 = this.U.j1 == this.W;
        C5930m21 c5930m21 = this.U.c;
        C2736a6 c2736a6 = c5930m21.a.G1;
        C1812Rk2 c1812Rk2 = new C1812Rk2(str2, str3, i2, z, z2, z3, (c2736a6 != null && c2736a6.m()) || ((c2627Zg1 = c5930m21.a.H1) != null && c2627Zg1.k()) || (((c4176fU1 = c5930m21.a.I1) != null && c4176fU1.e()) || (((j02 = c5930m21.a.J1) != null && j02.e()) || (((zi = c5930m21.a.M1) != null && zi.h()) || (((c5183jE2 = c5930m21.a.L1) != null && c5183jE2.f()) || ((bw0 = c5930m21.a.Q1) != null && bw0.j()))))), this.a0 || this.U.y0, this.U.Z != null, true, this.b0, C3937eb1.G1, false);
        AbstractC5143j53 abstractC5143j53A = AbstractC1916Sk2.a(c1812Rk2);
        try {
            C3937eb1.D(this.U, c1812Rk2, abstractC5143j53A, this.d0, this.c0, this.e0);
        } catch (Throwable unused) {
        }
        if (abstractC5143j53A instanceof C1604Pk2) {
            File file = AbstractC3806e6.a;
            switch (((C1604Pk2) abstractC5143j53A).c) {
                case 1:
                    str = "AGENTIC";
                    break;
                case 2:
                    str = "CUT";
                    break;
                case 3:
                    str = "NOT_USERS_TURN";
                    break;
                case 4:
                    str = "ALREADY_NUDGED";
                    break;
                case 5:
                    str = "TOOL_RUNNING";
                    break;
                case 6:
                    str = "CONFIRM_PENDING";
                    break;
                case 7:
                    str = "BACKGROUND_JOB";
                    break;
                case 8:
                    str = "NO_PROMISE";
                    break;
                case 9:
                    str = "QUESTION";
                    break;
                case 10:
                    str = "PROMISE_BEFORE_CALL";
                    break;
                case 11:
                    str = "HAND_OFF";
                    break;
                case 12:
                    str = "REFUSAL";
                    break;
                case TYPE_UINT32_VALUE:
                    str = "DELIVERED";
                    break;
                case TYPE_ENUM_VALUE:
                    str = "BEHAVIOUR";
                    break;
                case TYPE_SFIXED32_VALUE:
                    str = "USER_WAIT";
                    break;
                case 16:
                    str = "LOOKED";
                    break;
                case TYPE_SINT32_VALUE:
                    str = "HIS_STEP_FIRST";
                    break;
                case TYPE_SINT64_VALUE:
                    str = "WATCHING";
                    break;
                default:
                    throw null;
            }
            AbstractC3806e6.c("STALL skip=".concat(str.toLowerCase(Locale.ROOT)));
        } else if (abstractC5143j53A instanceof C1708Qk2) {
            C1708Qk2 c1708Qk2 = (C1708Qk2) abstractC5143j53A;
            if (!c1708Qk2.e) {
                File file2 = AbstractC3806e6.a;
                AbstractC8442vP2.j(AbstractC1329Mu.l("STALL shadow kind=", c1708Qk2.c.length(), c1708Qk2.d, " chars=", " after_call="), this.Y != null);
                return ug2;
            }
            C3302cC2 c3302cC2 = C3302cC2.a;
            C5911ly1 c5911ly1 = new C5911ly1("said", AbstractC5868ln2.p0(160, c1708Qk2.c));
            String str4 = this.b0;
            String strC = C3302cC2.c("liveStallNudge", c5911ly1, new C5911ly1("words", str4 != null ? AbstractC5868ln2.p0(300, str4) : "(upar wali baat)"));
            if (strC == null) {
                AbstractC3806e6.c("STALL nudge skipped: not in this bundle");
            } else {
                this.U.j1 = this.W;
                File file3 = AbstractC3806e6.a;
                String str5 = c1708Qk2.d;
                AbstractC8442vP2.j(AbstractC1329Mu.l("STALL nudge kind=", c1708Qk2.c.length(), str5, " chars=", " after_call="), this.Y != null);
                C3937eb1.z0(this.U, strC, true, false, 4);
                String str6 = this.b0;
                if (str6 != null && !AbstractC8011tn2.o(str6)) {
                    UH0 uh0 = UH0.a;
                    UH0.e(this.b0);
                }
            }
        }
        return ug2;
    }
}
