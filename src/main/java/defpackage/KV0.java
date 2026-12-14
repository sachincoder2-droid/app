package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class KV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ C3644dV0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ VV0 W;
    public final /* synthetic */ double X;
    public final /* synthetic */ double Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC2232Vl2 a0;
    public final /* synthetic */ InterfaceC2232Vl2 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KV0(C3644dV0 c3644dV0, String str, VV0 vv0, double d, double d2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3644dV0;
        this.V = str;
        this.W = vv0;
        this.X = d;
        this.Y = d2;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = interfaceC6123mk4;
        this.d0 = interfaceC6123mk5;
        this.e0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KV0(this.U, this.V, this.W, this.X, this.Y, this.Z, (InterfaceC6123mk1) this.a0, (InterfaceC6123mk1) this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        String str2;
        C0029Ag2 c0029Ag2;
        String str3;
        String str4;
        XU xu = XU.O;
        int i = this.T;
        String str5 = this.V;
        C3644dV0 c3644dV0 = this.U;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else if (i == 2) {
                str = this.S;
                Gg3.i(obj);
                str2 = str;
                c0029Ag2 = (C0029Ag2) obj;
                if (c0029Ag2 != null || (str4 = c0029Ag2.b) == null) {
                    str3 = str2;
                } else {
                    str3 = str4;
                }
                this.W.b(str2, str3, this.X, this.Y);
                this.S = null;
                this.T = 3;
                if (AbstractC9264yU0.j(this.U, this.Z, (InterfaceC6123mk1) this.a0, (InterfaceC6123mk1) this.b0, this.c0, this.d0, this.e0, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        this.T = 1;
        obj = c3644dV0.h(str5, this);
        if (obj == xu) {
            return xu;
        }
        String upperCase = (String) obj;
        if (upperCase == null) {
            upperCase = str5.toUpperCase(Locale.ROOT);
        }
        str = upperCase;
        this.S = str;
        this.T = 2;
        obj = c3644dV0.g(str, this);
        if (obj == xu) {
            return xu;
        }
        str2 = str;
        c0029Ag2 = (C0029Ag2) obj;
        if (c0029Ag2 != null) {
            str3 = str2;
        } else {
            str3 = str2;
        }
        this.W.b(str2, str3, this.X, this.Y);
        this.S = null;
        this.T = 3;
        if (AbstractC9264yU0.j(this.U, this.Z, (InterfaceC6123mk1) this.a0, (InterfaceC6123mk1) this.b0, this.c0, this.d0, this.e0, this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
