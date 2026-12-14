package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class JM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ String V;
    public final /* synthetic */ CG2 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ S72 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC0035Ai0 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ WU g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;
    public final /* synthetic */ InterfaceC6123mk1 i0;
    public final /* synthetic */ InterfaceC6123mk1 j0;
    public final /* synthetic */ InterfaceC6123mk1 k0;
    public final /* synthetic */ InterfaceC6123mk1 l0;
    public final /* synthetic */ C5412k6 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JM2(Context context, String str, CG2 cg2, boolean z, InterfaceC6123mk1 interfaceC6123mk1, S72 s72, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk6, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, C5412k6 c5412k6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = str;
        this.W = cg2;
        this.X = z;
        this.Y = interfaceC6123mk1;
        this.Z = s72;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = interfaceC6123mk4;
        this.d0 = interfaceC6123mk5;
        this.e0 = c1833Rq;
        this.f0 = interfaceC6123mk6;
        this.g0 = c3639dU;
        this.h0 = interfaceC6123mk7;
        this.i0 = interfaceC6123mk8;
        this.j0 = interfaceC6123mk9;
        this.k0 = interfaceC6123mk10;
        this.l0 = interfaceC6123mk11;
        this.m0 = c5412k6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        JM2 jm2 = new JM2(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, (C1833Rq) this.e0, this.f0, (C3639dU) this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, interfaceC4174fU);
        jm2.T = obj;
        return jm2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AbstractC5617ks abstractC5617ks;
        Object nu1;
        Object objH;
        XU xu = XU.O;
        int i = this.S;
        C5082is c5082is = C5082is.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.b0;
        InterfaceC6123mk1 interfaceC6123mk2 = this.a0;
        InterfaceC6123mk1 interfaceC6123mk3 = this.Y;
        Context context = this.U;
        CG2 cg2 = this.W;
        InterfaceC6123mk1 interfaceC6123mk4 = this.d0;
        InterfaceC6123mk1 interfaceC6123mk5 = this.c0;
        String str = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.T = (WU) this.T;
                this.S = 1;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C6153ms(null, context, str), this);
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                objH = obj;
            }
            abstractC5617ks = (AbstractC5617ks) objH;
        } catch (CancellationException e) {
            ArrayList arrayList = AbstractC6827pN2.a;
            interfaceC6123mk3.setValue(Boolean.FALSE);
            S72 s72 = this.Z;
            try {
                String strD = s72.D("agentic_llm_key_hint");
                String str2 = strD;
                if (strD == null) {
                    str2 = "";
                }
                int length = str2.length();
                nu1 = str2;
                if (length == 0) {
                    String strD2 = s72.D("agentic_llm_api_key");
                    if (strD2 == null) {
                        strD2 = "";
                    }
                    nu1 = AbstractC5868ln2.q0(4, strD2);
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            boolean z = nu1 instanceof NU1;
            Object obj2 = nu1;
            if (z) {
                obj2 = "";
            }
            String str3 = (String) obj2;
            if (str3.length() <= 0 || !str3.equals(AbstractC5868ln2.q0(4, AbstractC5868ln2.s0(str).toString()))) {
                interfaceC6123mk4.setValue(cg2.a(new Object[0], R.string.settings_voice_brain_save_cancelled));
                throw e;
            }
            interfaceC6123mk2.setValue(str3);
            interfaceC6123mk1.setValue("");
            AbstractC6827pN2.k(interfaceC6123mk5, true);
            throw e;
        } catch (Exception unused) {
            abstractC5617ks = c5082is;
        }
        ArrayList arrayList2 = AbstractC6827pN2.a;
        interfaceC6123mk3.setValue(Boolean.FALSE);
        boolean zB = AbstractC2894ag3.b(abstractC5617ks, C5082is.b);
        InterfaceC6123mk1 interfaceC6123mk6 = this.f0;
        if (zB) {
            interfaceC6123mk2.setValue(AbstractC5868ln2.q0(4, AbstractC5868ln2.s0(str).toString()));
            interfaceC6123mk1.setValue("");
            AbstractC6827pN2.k(interfaceC6123mk5, true);
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.e0;
            AbstractC6827pN2.g(interfaceC0035Ai0, context, interfaceC6123mk6);
            WU wu = this.g0;
            boolean z2 = this.X;
            if (z2) {
                AbstractC6827pN2.i((C3639dU) wu, this.h0, this.i0, this.W, this.Z, this.U, this.b0, this.j0, this.k0, this.f0, false);
            } else {
                String string = AbstractC5868ln2.s0(str).toString();
                AbstractC6827pN2.h(z2, (C3639dU) wu, this.j0, this.l0, this.m0, this.U, this.b0, (C1833Rq) interfaceC0035Ai0, this.f0, string);
            }
        } else if (abstractC5617ks instanceof C5349js) {
            AbstractC6827pN2.k(interfaceC6123mk5, false);
            C5349js c5349js = (C5349js) abstractC5617ks;
            interfaceC6123mk4.setValue(cg2.a(new Object[]{AbstractC6827pN2.p(cg2, C0675Gm0.g0(c5349js.a), c5349js.a, null)}, R.string.settings_voice_brain_not_saved));
            interfaceC6123mk6.setValue(Integer.valueOf(((Number) interfaceC6123mk6.getValue()).intValue() + 1));
        } else if (AbstractC2894ag3.b(abstractC5617ks, c5082is)) {
            AbstractC6827pN2.k(interfaceC6123mk5, false);
            interfaceC6123mk4.setValue(cg2.a(new Object[0], R.string.settings_voice_brain_save_failed));
        }
        return UG2.a;
    }
}
